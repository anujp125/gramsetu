# Known Issues
| ID | Module | Description | Status | Workaround | Task |
|---|---|---|---|---|---|
| T-080 | Android | Interactive cold-start and memory measurements on the 2 GB AVD have not been captured. Existing measurements are from the 3.54-GiB `RMX2156` and `Pixel_10_Pro` emulator. | Validation gap | Run the documented benchmark on the configured 2 GB AVD; do not report other emulator measurements as 2 GB results. | T-080 |
| T-081 | Android / usability | Supervised participant sessions for first-time and low-literacy users have not been run; only automated readiness checks and the study protocol are complete. | Validation gap | Run the zero-PII study under supervision using `USABILITY_STUDY_PROTOCOL.md` before reporting participant outcomes. | T-081 |
