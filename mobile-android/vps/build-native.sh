#!/usr/bin/env bash
set -euo pipefail

PROJECT_DIR="${1:-/var/www/eventverse/app/mobile-android}"
BUILD_ROOT="/opt/eventra-android-build"
ANDROID_HOME="$BUILD_ROOT/android-sdk"
ANDROID_SDK_ROOT="$ANDROID_HOME"
GRADLE_BIN="$BUILD_ROOT/gradle-8.11.1/bin/gradle"
RELEASE_DIR="$BUILD_ROOT/releases/native"

export ANDROID_HOME ANDROID_SDK_ROOT
mkdir -p "$RELEASE_DIR"
cd "$PROJECT_DIR"

"$GRADLE_BIN" --no-daemon clean assembleDebug bundleRelease
cp app/build/outputs/apk/debug/app-debug.apk "$RELEASE_DIR/Eventra-native-latest-debug.apk"
cp app/build/outputs/bundle/release/app-release.aab "$RELEASE_DIR/Eventra-native-latest-unsigned.aab"

"$ANDROID_HOME/build-tools/35.0.0/apksigner" verify --verbose \
  "$RELEASE_DIR/Eventra-native-latest-debug.apk"

sha256sum "$RELEASE_DIR/Eventra-native-latest-debug.apk" \
  "$RELEASE_DIR/Eventra-native-latest-unsigned.aab" > "$RELEASE_DIR/SHA256SUMS"
printf 'Native Eventra build completed: %s\n' "$(date -u +%FT%TZ)"
