## CASExchange Android Mediation Adapter Changelog
```kotlin
implementation("com.cleveradssolutions:cas-exchange:4.9.2")
```

### 4.9.2
- Updated OM SDK to 1.6.14.
- Fixed intent redirection in the in-app browser: `intent:` URLs can no longer target a specific component or selector.
- Fixed a possible ANR and crash while preparing video ads.
- Fixed missing click callbacks on custom end cards and duplicate click tracking in VAST ads.
- Fixed endless retries of stalled video downloads and playback of incomplete files.
- Fixed ad controls being overlapped by the navigation bar in landscape orientation.
- Added consumer ProGuard rules.

### 4.9.1
- Handle redirects on background

### 4.9.0
- Certified with CAS Exchange - 4.9.0

### 4.6.7
- Fixed crash in video player `getVolume` when the player is already released.
- Fixed intent redirection in the in-app browser: `intent:` URLs can no longer target a specific component or selector.

### 4.6.6
- Migrated from `com.google.android.exoplayer:exoplayer-ui` to `androidx.media3:media3-exoplayer`.

### 4.6.2
- Improved VAST media file selection.

### 4.6.0
- Improved banner impression tracking.
- Added support for the `[ERRORCODE]` macro for the VAST error URL.

### 4.5.2
- Fixed a rare issue with impression event URL for Interstitial.
- Requires CAS 4.5.4+ due to a known issue.

### 4.5.0
- Fixed Google Play transition handling.
- Added Intent URL support.
- Added url parameter `cas_open_in_browser` to open in external browser.

### 4.3.1
- Fixed rare crash with `NullPointerException` from Interstitial ad activity. Issue [#30](https://github.com/cleveradssolutions/CAS-Android/issues/30)
- Fixed ILRD collection for Native ads.

### 4.3.0
- Added Native ad support

### 4.1.0
- Fix vast regex to accept single quotes

### 4.0.2
- Improved ad content requests.

## Legacy Versions are incompatible with CAS 4.0

### 3.9.8
- Fixed rendering of some creatives.

### 3.9.7
- Update endpoint.

### 3.9.6
- Update endpoint.

### 3.9.4
- Added CAS marker for all advertising formats.
- Enabled mute sounds button for Video ads.

### 3.9.3
- Fixed critical ANR from Adapter initialization.

### 3.9.1
- Reorganization of internal resources

### 3.9.0
- Minor internal improvements

### 3.8.0
- Init version
