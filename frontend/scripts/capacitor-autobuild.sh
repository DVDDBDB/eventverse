#!/usr/bin/env bash
set -euo pipefail
APP_ROOT="/var/www/eventverse/app"
FRONTEND_DIR="$APP_ROOT/frontend"
STATE_DIR="/opt/eventra-android-build/state"
STATE_FILE="$STATE_DIR/last-capacitor-source.sha256"
LOCK_FILE="$STATE_DIR/capacitor-build.lock"
mkdir -p "$STATE_DIR"
[ -d "$FRONTEND_DIR/src" ] || exit 0

CURRENT_HASH="$(find "$FRONTEND_DIR/src" "$FRONTEND_DIR/public"   "$FRONTEND_DIR/package.json" "$FRONTEND_DIR/capacitor.config.json"   -type f -print0 | sort -z | xargs -0 sha256sum | sha256sum | awk '{print $1}')"
PREVIOUS_HASH="$(cat "$STATE_FILE" 2>/dev/null || true)"
[ "$CURRENT_HASH" = "$PREVIOUS_HASH" ] && exit 0

exec 9>"$LOCK_FILE"
flock -n 9 || exit 0
"$FRONTEND_DIR/scripts/build-capacitor-vps.sh" "$FRONTEND_DIR"
printf '%s\n' "$CURRENT_HASH" > "$STATE_FILE"
