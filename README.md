# EXPLORE – Android AI Face Sorting Gallery

**Tagline:** Every face has a place.

EXPLORE is an AI-powered Android gallery that accesses photos on the user's device,
automatically detects human faces, identifies recurring faces, and organizes photos
into collections based on the people appearing in them.

All processing is on-device. No photos are uploaded to external servers.

## Technology Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose (Material 3)
- **Architecture:** MVVM + Repository Pattern
- **Dependency Injection:** Hilt
- **Local Database:** Room (Phase 2+)
- **Photo Access:** Android MediaStore (Phase 2+)
- **Face Detection:** Google ML Kit (Phase 3+)
- **Face Recognition:** TensorFlow Lite / MobileFaceNet (Phase 3+)
- **Background Processing:** WorkManager (Phase 2+)
- **Async:** Kotlin Coroutines and Flow
- **Navigation:** Navigation Compose
- **Image Loading:** Coil
- **Version Control:** Git and GitHub

## Project Structure

```
app/
  core/
    common/          Reusable UI components (cards, avatars, chips, empty/loading states)
    designsystem/    Theme, typography, shapes, spacing, brand logo
    navigation/      NavHost, routes, bottom nav shell
    permissions/     Runtime permission helpers (Phase 2+)

  feature/
    onboarding/      Onboarding screens
    gallery/         Home / gallery screen
    people/          People list screen
    persondetails/   Person detail screen
    photoviewer/     Full-screen photo viewer
    scanning/        Scanning progress screen
    settings/        Settings screen
    common/          Mock data (Phase 1 only)

  data/
    local/           Data sources (Phase 2+)
    database/        Room entities, DAOs (Phase 2+)
    repository/      Repository implementations (Phase 2+)

  domain/
    model/           Person, Photo, Face domain models
    repository/      Repository interfaces
    usecase/         Use cases (Phase 2+)

  ai/
    facedetection/   ML Kit integration (Phase 3+)
    facerecognition/ TFLite embeddings (Phase 3+)
    clustering/      Cosine similarity clustering (Phase 3+)

  worker/            WorkManager workers (Phase 2+)
```

## Development Phases

| Phase | Focus | Status |
|-------|-------|--------|
| 1 | Frontend – Jetpack Compose UI with mock data | ✅ Complete (prototype) |
| 2 | Backend – MediaStore, permissions, Room database | Planned |
| 3 | AI – Face detection, recognition, clustering | Planned |
| 4 | Integration – Connect UI to real data layer | Planned |
| 5 | Testing & Optimization | Planned |

## Design Reference

UI/UX designs exported from Google Stitch are preserved in:

```
design_reference/stitch_explore_ai_gallery_app/
  explore_design_system.md   Design tokens (colors, typography, spacing, shapes)
  splash_screen/code.html    Splash screen design
  home_dashboard/code.html   Home / gallery screen design
  people_face_groups/code.html People / face groups screen design
```

## Build

```bash
./gradlew :app:assembleDebug
```

> Note: AGP plugin resolution requires network access to Google Maven / Gradle Plugin Portal.

## GitHub Workflow

Commits follow conventional commit style. Suggested sequence:

- `chore: initialize EXPLORE project`
- `feat: implement design system`
- `feat: build onboarding screens`
- `feat: implement gallery UI`
- `feat: implement people UI`
- `feat: implement photo viewer`
- `feat: implement settings UI`
- `feat: integrate MediaStore`
- `feat: implement local database`
- `feat: implement face detection`
- `feat: implement face recognition`
- `feat: integrate face sorting`
- `test: add application tests`
- `perf: optimize photo processing`

Do not push automatically. Ask before the first push and whenever a push requires authorization.

## Privacy

All face detection, recognition, and clustering runs entirely on the device.
Photos are never copied, modified, or uploaded. Only photo references and metadata
are stored locally.
