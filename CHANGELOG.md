# Changelog

## [1.8.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.8.0)

- Added new data types: **`basal energy burned`**, **`heart rate variability`**, **`hydration`**, **`nutrition`**, **`oxygen saturation`**, **`respiratory rate`**, **`resting heart rate`** (#16, read-only on iOS and watchOS), and **`VO2 max`**
- Added **`Volume`** unit (`liters`, `milliliters`)
- Fixed **`active energy burned`** mapping on Android Health Connect to use `ActiveCaloriesBurnedRecord` instead of `TotalCaloriesBurnedRecord` (#17)
- Updated Gradle (`9.6.0`), AGP (`9.5.3`), Kotlin (`2.4.21`), Compose Multiplatform (`1.13.0`), SKIE (`0.10.16`), and dependencies

## [1.7.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.7.0)

- Added support for Android Health Connect **`PERMISSION_READ_HEALTH_DATA_HISTORY`** permission (`hasReadHealthDataHistoryPermission` & `requestReadHealthDataHistoryPermission`) (#15)
- Added **`openSystemHealthSettings`** to `HealthManager` for launching system health settings screens across Android (Health Connect & Google Fit) and iOS
- Added detailed KDoc documentation & notes on **Health Connect permission revocation** (Android process death requirement)

## [1.6.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.6.0)

- Added **duration-grouped aggregation** support (`aggregateGroupByDuration`) across Health Connect and HealthKit
- Added type-safe duration-grouped extension functions (`aggregateStepsGroupByDuration`, `aggregateWeightGroupByDuration`, etc.)
- Added **CONTRIBUTING.md** and **Pull Request template** to standardise project contributions
- Improved empty state handling and multi-metric statistic pairing (e.g., BloodPressure)

## [1.5.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.5.0)

- Target Android SDK 37 (Android 17)
- Kotlin 2.4.0, Compose Multiplatform 1.11.1, and Coroutines 1.11.0
- SKIE 0.10.13, AGP 9.2.1, and general dependency updates
- Dropped legacy `iosX64` build target

## [1.4.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.4.0)

- Added **active energy burned** data type
- Added **distance** data type
- Fix **menstrual flow** mapping on iOS
- Fix **body fat** percentage scaling on iOS

## [1.3.1](https://github.com/vitoksmile/HealthKMP/releases/tag/1.3.1)

- Fix iOS HealthKit Metadata (Device Info) (#11)

## [1.3.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.3.0)

- Added **background health data synchronization** support
- Added support for **background permissions** on Android (Health Connect)
- Decoupled **Google Fit** and added **HealthManagerFactoryOptions** to optionally disable it

## [1.2.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.2.0)

- Added **energy** unit (calories, kilocalories, joules, kilojoules)
- Added **totalDistance** and **totalEnergyBurned** to **exercise** record
- Kotlin 2.3.20 & SKIE 0.10.11

## [1.1.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.1.0)

- AGP 9

## [1.0.1](https://github.com/vitoksmile/HealthKMP/releases/tag/1.0.1)

- fix: typo in aggegratePower → aggregatePower

## [1.0.0](https://github.com/vitoksmile/HealthKMP/releases/tag/1.0.0)

- Kotlin 2.3.0

## [0.0.17](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.17)

- Added **menstruation** data type
- Added **ovulation test** data type
- Added **sexual activity** data type

## [0.0.16](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.16)

- Added **cycling pedaling cadence** data type
- Added **power** data type

## [0.0.15](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.15)

Breaking change:
- Update kotlinx-datetime to 0.7.1

## [0.0.14](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.14)

- Added **exercise** data type

## [0.0.13](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.13)

- Added **body fat** data type
- Added **lean body mass** data type

## [0.0.12](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.12)

- Regional preferences - temperature

## [0.0.11](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.11)

- Added **blood glucose** data type
- Added **blood pressure** data type
- Added **body temperature** data type
- Added **height** data type

## [0.0.10](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.10)

- Added watchOS support

## [0.0.9](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.9)

- Interoperability with Swift/Objective-C

## [0.0.8](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.8)

- Added metadata

## [0.0.7](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.7)

- Added **heart rate** data type

## [0.0.6](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.6)

- Read aggregated data

## [0.0.5](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.5)

- Added **sleep** data type

## [0.0.4](https://github.com/vitoksmile/HealthKMP/releases/tag/0.0.4)

- Published to [MavenCentral](https://central.sonatype.com/search?namespace=com.viktormykhailiv&name=health-kmp)

## [0.0.3](https://github.com/vitoksmile/HealthKMP/releases/tag/v0.0.3)

- Google Fit integration

## [0.0.2](https://github.com/vitoksmile/HealthKMP/releases/tag/v0.0.2)

- Read & write health data

## [0.0.1](https://github.com/vitoksmile/HealthKMP/releases/tag/v0.0.1)

- Check if Health provider is available
- Check if Health provider is authorized (has access to data)
- Request authorization to health data: steps, weight
- Revoke authorization for health data