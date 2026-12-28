## AppLovin Android Mediation Adapter Changelog
```kotlin
implementation("com.cleveradssolutions:applovin:13.7.1.0")
```

### 13.7.1.0
- Certified with AppLovin - 13.7.1
- Declared the `android.hardware.wifi` feature as optional so that devices without Wi-Fi are not filtered out on Google Play.
- Compatibility improvements for CAS 4.9.0.

### 13.7.0.0
- Certified with AppLovin - 13.7.0

### 13.6.4.3
- Fixed impression callbacks for Native Ads.

### 13.6.4.2
- Minor improvements

### 13.6.4.1
- Compatibility improvements for CAS 4.8.3.

### 13.6.4.0
- Certified with AppLovin - 13.6.4

### 13.6.3.3
- Fixed an issue where Banner ad impressions occasionally failed to register.

### 13.6.3.2
- Fixed a rare loading freeze that occurred in some configurations.

### 13.6.3.1
- Improved performance.

### 13.6.3.0
- Certified with AppLovin - 13.6.3

### 13.6.2.3
- Compatibility improvements for CAS 4.7.3.

### 13.6.2.2
- Reverted "Optimized Native Ads rendering" due to a regression in ad click handling.

### 13.6.2.1
- Optimized Native Ads rendering.
- Compatibility improvements for CAS 4.7.0.

### 13.6.2.0
- Certified with AppLovin - 13.6.2

### 13.6.0.0
- Certified with AppLovin - 13.6.0

### 13.5.1.2
- Improved performance.

### 13.5.1.1
- Fixed an issue with Waterfall banner and interstitial loading when the Unit ID was empty.
- Requires CAS 4.5.4+ due to a known issue.

### 13.5.1.0
- Certified with AppLovin - 13.5.1

### 13.5.0.1
- Rollback AppLovin 13.4.0 to avoid build error from `com/android/vending/licensing/ILicensingService.class`.

### 13.5.0.0
- Certified with AppLovin - 13.5.0

### 13.3.1.2
- Fixed a rare issue where information about displayed ads could be lost, preventing ILRD from being sent.

### 13.3.1.1
- Added additional context to ad display error logs.

### 13.3.1.0
- Certified with AppLovin - 13.3.1

### 13.3.0.0
- Certified with AppLovin - 13.3.0

### 13.2.0.0
- Certified with AppLovin - 13.2.0
- Added Native and AppOpen ad support

## Legacy Versions are incompatible with CAS 4.0

### 13.1.0.0
- Certified with AppLovin - 13.1.0

### 13.0.1.0
- Certified with AppLovin - 13.0.1

### 12.6.1.0
- Certified with AppLovin - 12.6.1

### 12.6.0.0
- Certified with AppLovin - 12.6.0

### 12.5.0.0
- Certified with AppLovin - 12.5.0

### 12.4.3.0
- Certified with AppLovin - 12.4.3

### 12.4.2.0
- Certified with AppLovin - 12.4.2

### 12.3.1.0
- Certified with AppLovin - 12.3.1

### 12.2.0.0
- Updated the minimum required CAS SDK version to 3.5.3.
- Certified with AppLovin - [12.2.0]

### 12.1.0.0
- Updated the minimum required CAS SDK version to 3.5.0.
- Certified with AppLovin - [12.1.0]

### 11.11.3.2
- Updated the minimum required CAS SDK version to 3.4.1.

### 11.11.3.1
- Updated the minimum required CAS SDK version to 3.3.0.

### 11.11.3.0
- Updated the minimum required CAS SDK version to 3.2.5.
- Certified with AppLovin - [11.11.3]

### 11.11.2.0
- Updated the minimum required CAS SDK version to 3.2.4.
- Certified with AppLovin - [11.11.2]

### 11.11.1.0
- Updated the minimum required CAS SDK version to 3.2.2.
- Certified with AppLovin - [11.11.1]

### 11.11.0.0
- Updated the minimum required CAS SDK version to 3.2.1.
- Certified with AppLovin - [11.11.0]

### 11.10.1.3
- Updated the minimum required CAS SDK version to 3.2.0.

### 11.10.1.0
- Updated the minimum required CAS SDK version to 3.1.8.
- Certified with applovin - [11.10.1]
- Fixed impression data collection from Rewarded Ad format.

### 11.10.0.0
- Updated the minimum required CAS SDK version to 3.1.7.
- Certified with AppLovin - [11.10.0]

### 11.9.0.0
- Updated the minimum required CAS SDK version to 3.1.3.
- Certified with AppLovin - [11.9.0]

### 11.8.2.1
- Updated the minimum required CAS SDK version to 3.1.2.
- Improved revenue precision in impression event

### 11.8.2.0
- Updated the minimum required CAS SDK version to 3.1.1.
- Certified with AppLovin - [11.8.2]

### 11.8.1.0
- Updated the minimum required CAS SDK version to 3.0.2.
- Certified with AppLovin - [11.8.1]

### 11.7.1.0
- Updated the minimum required CAS SDK version to 3.0.1.
- Certified with AppLovin - [11.7.1]

### 11.7.0.0
- Updated the minimum required CAS SDK version to 3.0.0.
- Certified with AppLovin - [11.7.0]
- Increased precision of ad revenue value for automatic analytics collection.

### 11.6.0.0
- Updated the minimum required CAS SDK version to 2.9.8.
- Certified with AppLovin - [11.6.0]

### 11.5.5.0
- Updated the minimum required CAS SDK version to 2.9.6.
- Certified with AppLovin - [11.5.5]

### 11.5.3.0
- Updated the minimum required CAS SDK version to 2.9.4.
- Certified with AppLovin - [11.5.3]

### 11.5.2.0
- Updated the minimum required CAS SDK version to 2.9.3.
- Certified with AppLovin - [11.5.2]
- Fixed a rare bug where some ad zones were not active.
- Disabled user reward from AppLovin `onRewardedVideoCompleted` callback as incorrect reward could occur.
> The reward will only be given from AppLoving `userRewardVerified` callback.

### 11.4.5.0
- Updated the minimum required CAS SDK version to 2.8.6.
- Certified with AppLovin - [11.4.5]

### 11.4.4.0
- Updated the minimum required CAS SDK version to 2.8.3.
- Certified with AppLovin - [11.4.4]

### 11.4.2.0
- Updated the minimum required CAS SDK version to 2.8.1.
- Certified with AppLovin - [11.4.2]
- Age restrictions do not apply when `Audience.UNDEFINED` is selected.

### 11.3.3.0
- Updated the minimum required CAS SDK version to 2.7.2.
- Certified with AppLovin - [11.3.3]
