# Study Planner

Study Planner is an Android app that helps students organize their study tasks:
homework, exams and projects. Users sign in with their email, add tasks by
subject, set priority and due date, mark tasks as completed and track their
progress. The app also suggests books for each subject and sends daily
reminders about unfinished tasks.

## Main features

- **Authentication** – sign up, sign in and sign out with email and password
  (Firebase Authentication), with input validation and readable error messages.
  The start screen depends on whether the user is already signed in.
- **Task list** – all study tasks in one list, with filter chips by subject
  (Math, Physics, Programming, English, History) and an empty state.
- **Add / edit tasks** – a form with title, description, subject, priority
  (Low, Medium, High) and due date, with validation errors shown in the form.
- **Task details** – view a task, mark it as completed, edit it, or delete it
  after a confirmation dialog.
- **Statistics** – overall progress and progress per subject.
- **Books** – book suggestions for a task's subject from the Open Library API,
  with cover images and loading, error (with retry) and empty states.
- **Local storage** – tasks are saved in a Room database, so they stay on the
  device after the app is closed.
- **Settings** – dark theme switch (saved with DataStore), daily study
  reminders switch, a button to send a test reminder, and the signed-in account
  with a sign out button.
- **Reminders** – a background WorkManager job counts unfinished tasks and
  shows a notification (asks for notification permission on Android 13+).

## Technologies used

| Area | Technology |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Architecture | MVVM (ViewModel + StateFlow), Repository pattern |
| Navigation | Navigation Compose |
| Asynchronous work | Kotlin Coroutines, Flow |
| Local database | Room (with KSP) |
| Preferences | DataStore Preferences |
| Networking | Retrofit, kotlinx.serialization |
| Image loading | Coil |
| Background work | WorkManager, notifications |
| Authentication | Firebase Authentication |
| External API | [Open Library Subjects API](https://openlibrary.org/developers/api) |
| Build | Gradle (Kotlin DSL), version catalog |

Minimum SDK: 24 · Target SDK: 37

## Project structure

```
app/src/main/java/com/example/studyplanner/
├── components/   # Reusable Compose UI (TaskCard, BookCard, chips, top bar…)
├── data/         # Repositories (tasks, books, settings, auth)
│   └── local/    # Room database, DAO and entity
├── model/        # StudyTask, Subject, Priority, Book
├── navigation/   # AppNavHost and routes
├── network/      # Retrofit API, DTOs and instance
├── reminder/     # WorkManager worker, scheduler and notification
├── screens/      # App screens
├── ui/theme/     # Colors, typography and theme
└── viewModel/    # ViewModels and UI states
```

## Screenshots

| Login | Task list | Add / edit task |
| :---: | :---: | :---: |
| ![Login](screenshots/login.png) | ![Task list](screenshots/task_list.png) | ![Add task](screenshots/add_task.png) |

| Task details | Statistics | Books |
| :---: | :---: | :---: |
| ![Task details](screenshots/task_detail.png) | ![Statistics](screenshots/stats.png) | ![Books](screenshots/books.png) |

| Settings | Dark theme | Reminder |
| :---: | :---: | :---: |
| ![Settings](screenshots/settings.png) | ![Dark theme](screenshots/dark_theme.png) | ![Reminder](screenshots/reminder.png) |

## How to run

1. Clone the repository:
   `git clone https://github.com/amurbuy/study-planner.git`
2. Open the project in Android Studio.
3. Make sure `app/google-services.json` is present and that Email/Password
   sign-in is enabled in the Firebase project.
4. Sync Gradle and run the `app` configuration on an emulator or device
   (Android 7.0+ with internet access for Books and sign in).

## Team members and contributions

| Member | Contributions |
| --- | --- |
| **amurbuy** | Project setup and initial README; task data model and repository with sample data; ViewModels for the task list (filter and toggle), task form (validation and form state), task details (load and delete) and statistics; app theme colors and typography; reusable `TaskCard`, `SubjectChip` and `PriorityChip` components; `TaskListScreen` with subject filter and empty state; `AddEditTaskScreen` with validation errors; **Books feature** – Open Library API with Retrofit and kotlinx.serialization, `BookRepository`, `BooksViewModel` and `BooksUiState`, `BooksScreen` and `BookCard` with Coil, opening books from task details; **Reminders** – notification channel, `ReminderWorker`, `ReminderScheduler`, reminders preference in DataStore, daily reminders switch with permission request and test reminder button. |
| **Leg-end1** | `AppTopBar` with optional back button; `TaskDetailScreen` with delete confirmation dialog; `StatsScreen` with overall and per-subject progress; **Navigation** – `AppNavHost` and routes for add, edit, details, stats, settings and login; **Room database** – `TaskEntity`, `TaskDao`, `StudyPlannerDatabase` and storing tasks through `TaskRepository` with coroutines; **Settings** – `SettingsRepository` with DataStore, `SettingsViewModel`, `SettingsScreen` with dark theme switch; **Authentication** – Firebase setup, `AuthRepository`, `AuthViewModel`, `LoginScreen` with validation and readable errors, choosing the start screen by sign-in state, showing the signed-in account and sign out in Settings. |
