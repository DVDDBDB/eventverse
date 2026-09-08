# Eventra Android

Native Android customer-app prototype for Eventra. It uses native Java views and contains no WebView.

- Application ID: `com.raybotix.eventra`
- App name: `Eventra`
- Minimum SDK: 24
- Target/compile SDK: 36
- Initial flow: Discover → Event details → Ticket selection
- Brand: exact Eventra logo, red `#E63946`, black `#0A0A0B`

## Build

Create `signing.properties` beside this file with `storeFile`, `storePassword`,
`keyAlias`, and `keyPassword`, then run:

```bash
./gradlew clean assembleRelease bundleRelease
```

Never commit the keystore or `signing.properties`.
