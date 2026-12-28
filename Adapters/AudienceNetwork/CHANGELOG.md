## Meta Audience Network Android Mediation Adapter Changelog
```kotlin
implementation("com.cleveradssolutions:facebook:6.22.1.0")
``` 

### 6.22.1.0
- Certified with Audience Network - 6.22.1
- Removed redundant consumer ProGuard rules.

### 6.22.0.1
- Migrated native AdOptions rendering to Facebook's preferred position API using AdChoicesPlacement.

### 6.22.0.0
- Certified with Audience Network - 6.22.0

### 6.21.0.1
- Removed deprecated integration error.

### 6.21.0.0
- Certified with Audience Network - 6.21.0

### 6.20.0.1
- Compatibility improvements for CAS 4.4.1.

### 6.20.0.0
- Certified with Meta Audience Network - 6.20.0

### 6.19.0.1
- Added Native and AppOpen ad support

## Legacy Versions are incompatible with CAS 4.0

### 6.19.0.0
- Certified with Meta Audience Network - 6.19.0

### 6.18.0.1
- No longer requires cleartext traffic permission to localhost.

### 6.18.0.0
- Certified with Meta Audience Network - 6.18.0

### 6.17.0.1
- Internal improvements.

### 6.17.0.0
- Certified with Meta Audience Network - 6.17.0

### 6.16.0.1
- Updated the minimum required CAS SDK version to 3.4.1.

### 6.16.0.0
- Updated the minimum required CAS SDK version to 3.2.5.
- Certified with Meta Audience Network - 6.16.0

### 6.15.0.1
- Updated the minimum required CAS SDK version to 3.2.4.
- Minor improvements.

### 6.15.0.0
- Updated the minimum required CAS SDK version to 3.2.2.
- Certified with Meta Audience Network - 6.15.0

### 6.14.0.2
- Updated the minimum required CAS SDK version to 3.2.0.

### 6.14.0.1
- Updated the minimum required CAS SDK version to 3.1.8.
- Internal minor improvements

### 6.14.0.0
- Updated the minimum required CAS SDK version to 3.1.3.
- Certified with Audience Network - 6.14.0

### 6.13.7.0
- Updated the minimum required CAS SDK version to 3.1.1.
- Certified with Meta Audience Network - 6.13.7

### 6.12.0.3
- Updated the minimum required CAS SDK version to 3.0.1.
- Fixed incorrect warning

### 6.12.0.1
- Updated the minimum required CAS SDK version to 2.9.7.
- Minor fixes.

### 6.12.0.0
- Updated the minimum required CAS SDK version to 2.9.3.
- Certified with Meta Audience Network - 6.12.0
- Added an alternative way to implement Meta Data Processing Options using a new  `AudienceNetworkSettings.setDataProcessingOptions()` in `com.cleversolutions.adapters` package.
> The settings class is available in the application without the implementation of the Audience Network SDK dependency.

### 6.11.0.3
- Updated the minimum required CAS SDK version to 2.8.5.
- Improved performance.

### 6.11.0.2
- Updated the minimum required CAS SDK version to 2.8.4.
- Improved first bidding request.

### 6.11.0.1
- Updated the minimum required CAS SDK version to 2.8.3.
- Improved stability of Meta Audience Network Data processing options

### 6.11.0.0
- Updated the minimum required CAS SDK version to 2.8.1.
- Certified with Meta Audience Network - 6.11.0
- Allowed monetization when `Audience.UNDEFINED` is selected and not available when `Audience.CHILDREN` is selected.

### 6.10.0.1
- Updated the minimum required CAS SDK version to 2.7.3.
- Removed not used components.

### 6.10.0.0
- Updated the minimum required CAS SDK version to 2.7.2.
- Certified with Meta Audience Network - 6.10.0.0
- Update internal configuration.
