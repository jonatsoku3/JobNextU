# ![JobNextU — Android job board](docs/neon/cover.svg?v=action1)

Students can post a job, apply for it from another account and follow the decision on the same Android device. The entire demo runs against one local SQLite database.

[Database](app/src/main/java/com/example/jobnextu/database/DBHelper.java) · [Screens](app/src/main/java/com/example/jobnextu/activities) · [Portfolio](https://github.com/jonatsoku3)

## Try both sides of a job application

![A job owner posts a vacancy, a student applies and both can follow its status](docs/neon/flow.svg)

1. Sign in as **student1** and add a job with a title, description, salary and location. Try “Weekend café assistant” in Chiang Mai.
2. Close and reopen the app on the **same device**. Sign in as **student2**, open the listing and apply. Reopen the home screen if the list is stale.
3. Return as **student1** and open your jobs to review the applicant. Switch back to **student2** to check the decision in your applications.

Both demo accounts use `1234`. The app seeds these credentials in plain text on first launch. Use fictitious data only. Each installation has its own records and there is no server-side authentication or sync.

## Run locally

Open the repository root in Android Studio with JDK 17 and Android SDK 36. Sync Gradle and run the **app** configuration on an API 35 or newer device or emulator.

For a debug build, run `./gradlew assembleDebug` on macOS or Linux, or `.\gradlew.bat assembleDebug` on Windows.

## Follow an application through the code

- [JobDetailActivity](app/src/main/java/com/example/jobnextu/activities/JobDetailActivity.java) handles the Apply action. In the database, each application connects a job ID to a student ID.
- [ApplicantAdapter](app/src/main/java/com/example/jobnextu/adapters/ApplicantAdapter.java) handles the owner's decision. [MyApplicationsActivity](app/src/main/java/com/example/jobnextu/activities/MyApplicationsActivity.java) loads the student's applications.
- [SessionManager](app/src/main/java/com/example/jobnextu/utils/SessionManager.java) stores the active user ID in SharedPreferences.

<details>
<summary>แนะนำโปรเจกต์ภาษาไทย</summary>

แอปหางานสำหรับนักศึกษา ทดลองลงประกาศด้วยบัญชี student1 แล้วใช้ student2 สมัครงานบนเครื่องเดียวกัน เจ้าของประกาศตรวจรายชื่อผู้สมัครและเปลี่ยนสถานะได้ ข้อมูลเก็บใน SQLite บนเครื่อง ใช้ข้อมูลสมมติเท่านั้น

</details>

[05 / 06](https://github.com/jonatsoku3) · [Next project — JONAT Super Clean →](https://github.com/jonatsoku3/JONAT-Super-Clean)
