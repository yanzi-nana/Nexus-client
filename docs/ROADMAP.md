# NEXUS implementation roadmap

This roadmap tracks the Android app foundation and supported companion features.

## Foundation
- [x] Kotlin + Jetpack Compose Android application
- [x] Android 10 (API 29) minimum
- [x] Home, Modules and Settings navigation
- [x] Modular feature registry
- [x] Basic device memory and thermal metrics reader
- [x] Unit tests for the feature registry
- [x] GitHub Actions build, lint, test and APK artifact workflow

## Next iterations
- [ ] Surface device metrics in a dedicated Performance screen
- [ ] Persist theme and layout preferences with DataStore
- [ ] Add an in-app diagnostics log with export controls
- [ ] Define the public API contract with the website/backend team
- [ ] Integrate account/key status without embedding server secrets
- [ ] Add UI tests and accessibility checks
- [ ] Add release signing through repository secrets after owner setup

## Platform boundaries

Performance data is limited to information Android exposes to this application. Device thermal status is a system-level status, not a direct temperature reading. The project does not include process injection, memory editing, protection bypasses, or modifications to third-party game processes.
