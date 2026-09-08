#!/usr/bin/env bash
set -euo pipefail

FRONTEND_DIR="${1:-/var/www/eventverse/app/frontend}"
OUTPUT_DIR="/opt/eventra-android-build/releases/capacitor"
export REACT_APP_BACKEND_URL="https://eventverse.raybotixdigital.online"
export ANDROID_HOME="/opt/eventra-android-build/android-sdk"
export ANDROID_SDK_ROOT="$ANDROID_HOME"

mkdir -p "$OUTPUT_DIR"
cd "$FRONTEND_DIR"

if command -v corepack >/dev/null 2>&1; then corepack enable >/dev/null 2>&1 || true; fi
yarn install --network-timeout 600000
yarn build

if [ ! -d android ]; then
  npx cap add android
fi
npx cap sync android

MANIFEST="$FRONTEND_DIR/android/app/src/main/AndroidManifest.xml"
python3 - "$MANIFEST" <<'PY'
from pathlib import Path
import sys
p=Path(sys.argv[1])
s=p.read_text()
perms=[
 '    <uses-permission android:name="android.permission.CAMERA" />',
 '    <uses-permission android:name="android.permission.RECORD_AUDIO" />',
 '    <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />'
]
anchor='<application'
for line in reversed(perms):
    if line.strip() not in s:
        s=s.replace(anchor,line+'\n\n    '+anchor,1)

deep_link = """        <intent-filter>
            <action android:name="android.intent.action.VIEW" />
            <category android:name="android.intent.category.DEFAULT" />
            <category android:name="android.intent.category.BROWSABLE" />
            <data android:scheme="eventra" android:host="auth" />
        </intent-filter>"""
if 'android:scheme="eventra"' not in s:
    s=s.replace('    </activity>', deep_link+'\n    </activity>',1)
p.write_text(s)
PY

cd "$FRONTEND_DIR/android"
./gradlew --no-daemon clean assembleDebug bundleRelease

cp app/build/outputs/apk/debug/app-debug.apk "$OUTPUT_DIR/Eventra-full-webapp-latest-debug.apk"
cp app/build/outputs/bundle/release/app-release.aab "$OUTPUT_DIR/Eventra-full-webapp-latest-unsigned.aab"

"$ANDROID_HOME/build-tools/35.0.0/apksigner" verify --verbose   "$OUTPUT_DIR/Eventra-full-webapp-latest-debug.apk"
sha256sum "$OUTPUT_DIR/Eventra-full-webapp-latest-debug.apk"   "$OUTPUT_DIR/Eventra-full-webapp-latest-unsigned.aab" > "$OUTPUT_DIR/SHA256SUMS"
printf 'Eventra Capacitor build completed: %s\n' "$(date -u +%FT%TZ)"
