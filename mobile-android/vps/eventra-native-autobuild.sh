#!/usr/bin/env bash
set -euo pipefail

APP_ROOT="/var/www/eventverse/app"
MOBILE_DIR="$APP_ROOT/mobile-android"
STATE_DIR="/opt/eventra-android-build/state"
STATE_FILE="$STATE_DIR/last-mobile-source.sha256"
LOCK_FILE="$STATE_DIR/native-build.lock"
mkdir -p "$STATE_DIR"

[ -d "$MOBILE_DIR" ] || exit 0
CURRENT_HASH="$(find "$MOBILE_DIR" -type f \
  ! -path '*/build/*' ! -path '*/.gradle/*' \
  -print0 | sort -z | xargs -0 sha256sum | sha256sum | awk '{print $1}')"
PREVIOUS_HASH="$(cat "$STATE_FILE" 2>/dev/null || true)"
[ "$CURRENT_HASH" = "$PREVIOUS_HASH" ] && exit 0

exec 9>"$LOCK_FILE"
flock -n 9 || exit 0
"$MOBILE_DIR/vps/build-native.sh" "$MOBILE_DIR"
printf '%s\n' "$CURRENT_HASH" > "$STATE_FILE"
