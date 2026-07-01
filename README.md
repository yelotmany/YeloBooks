# YeloBooks

## Setup

The app fetches books from the Google Books API. Before building or running the project, create a
`yelobooks.properties` file in the `app/` directory and add your API key:

```
BOOKS_API_KEY=your_api_key_here
```

You can obtain a key from the [Google Cloud Console](https://console.cloud.google.com/) by enabling
the Books API for your project.

## Testing strategy

There are three kinds of tests in this project:

| Kind         | Runner          | Runs on                            | What it verifies                                                                                                  |
| ------------ | --------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------ |
| Unit         | `JUnit4`        | JVM                                  | Pure logic — mappers, interactors, fakes. No Android framework.                                                    |
| Robolectric  | `AndroidJUnit4` | JVM (simulated Android framework)   | Integration with Room, Compose, or other framework APIs that need a simulated Android environment.                |
| Instrumented | `AndroidJUnit4` | Real device / emulator              | End-to-end behavior that depends on the real OS, real rendering, or multiple real components wired together (e.g. navigation, Hilt-backed UI flows). |

Unit and Robolectric tests live under `app/src/test`; instrumented tests live under
`app/src/androidTest`.

### Naming convention

When a class has both a fast, fake-backed unit test and a slower Room/Robolectric-backed
version, the Robolectric variant is suffixed `...PersistenceTest`:

- `BookRepositoryImplTest` — unit test, fakes `RemoteDataSource`/`BookLocalDataSource`.
- `BookRepositoryImplPersistenceTest` — Robolectric, real in-memory Room, driven end-to-end
  through the `RemoteMediator`.

Examples:
- Unit: `domain/home/interactor/HomeInteractorImplTest.kt`, `data/book/mapper/BookDataMapperTest.kt`
- Robolectric: `data/book/database/dao/BookDaoTest.kt`, `ui/home/view/HomeScreenTest.kt`
- Instrumented: `androidTest/.../ui/navigation/MainNavDestinationInstrumentedTest.kt`

### Running the tests

- Unit + Robolectric (both run together via the JVM unit test task):
  `./gradlew :app:testDebugUnitTest`
- Instrumented (needs a connected device or emulator):
  `./gradlew :app:connectedDebugAndroidTest`

### Choosing a kind for a new test

- Default to a plain **unit** test: write against an interface and a fake, no Android framework
  involved.
- Reach for **Robolectric** only when the thing under test genuinely needs Room, Compose
  semantics, or another piece of the Android framework.
- Reach for an **instrumented** test only when the behavior can't be verified without a real
  device/emulator (real navigation, real Hilt graph, real rendering).
