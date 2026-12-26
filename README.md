# Quiz-application

A desktop quiz app in Java Swing. Register, pick a subject (Java, Physics or Maths), answer 10 questions with 15 seconds each, and see your score on the leaderboard.

![Quiz screen](screenshots/quiz.png)
![Leaderboard](screenshots/leaderboard.png)

## Features

- Register and log in, with salted SHA-256 password hashing
- 10 multiple-choice questions per subject
- 15-second timer that moves to the next question when time runs out
- One 50-50 "Help" per quiz, which switches off two wrong options
- Scores saved in MySQL, with a top-10 leaderboard

## Tech

Java, Swing, JDBC, MySQL

## Run it

You need Java 8 or later and MySQL.

1. Create the database. The app creates the tables itself.

   ```sql
   CREATE DATABASE login_schema;
   ```

2. Set your MySQL password. The app connects as `root`; to change that, edit `src/constants/CommonConstants.java`.

   ```bash
   export DB_PASSWORD=your_mysql_password
   ```

3. Compile and run (macOS or Linux):

   ```bash
   mkdir -p out
   javac -encoding UTF-8 -cp lib/mysql-connector-j-9.2.0.jar -d out $(find src -name "*.java")
   cp -r src/icons out/
   java -cp out:lib/mysql-connector-j-9.2.0.jar quiz.app.AppLauncher
   ```

In IntelliJ, run `quiz.app.AppLauncher` and add `DB_PASSWORD` under Run > Edit Configurations > Environment variables.
