# QUIZZ APP
1.  Project Overview<hr>

For my semester project in Mobile Application Development, I developed a fully functional Quiz App as a native Android application using Java. Unlike cross-platform frameworks, this app was built entirely in Java with Android Studio, using core Android components like Activities, Intents, XML layouts, and SharedPreferences.<hr>

The goal of this project was to build a real, working mobile application that demonstrates the fundamental concepts of Android development I have studied throughout this course — including Activity lifecycle, UI design with XML, user input handling, data persistence, and timer-based logic.<hr>

2.  What I Built<hr>

The app has 4 separate screens, each built as its own Android Activity:<hr>

Activity 1 — Home Screen (HomeActivity.java)<hr>
The launch screen of the app. The user selects a quiz category from four options: Science, History, Sports, and Technology. Each category is displayed as a CardView. When a category is selected, it highlights in the accent color. The Start Quiz button is only effective after a category is chosen. There is also a Leaderboard button at the bottom.<hr>

Activity 2 — Quiz Screen (QuizActivity.java)<hr>
The main gameplay screen. It displays one question at a time from the selected category with four answer buttons. A 15-second CountDownTimer runs for each question, with a ProgressBar that changes color from green to yellow to red as time runs out. When the user selects an answer, correct options turn green and wrong ones turn red with instant feedback text.<hr>

Activity 3 — Result Screen (ResultActivity.java)<hr>
Displayed after all 5 questions are answered. Shows the final score inside a styled circle, a motivational message based on performance percentage, and a stats row showing correct, wrong, and skipped counts. The score is automatically saved to SharedPreferences. Three buttons allow the user to retry, view the leaderboard, or go back home.<hr>

Activity 4 — Leaderboard Screen (LeaderboardActivity.java)<hr>
Displays the top 10 scores from all previous sessions. Scores are loaded from SharedPreferences and displayed in a dynamically built list using LayoutInflater. The top 3 entries are highlighted with gold, silver, and bronze medals. If no scores exist yet, an empty state message is shown.<hr>

3.  Features Implemented<hr>

•20 questions across 4 categories (Science, History, Sports, Technology)<hr>
•15-second countdown timer per question using Android CountDownTimer class<hr>
•Timer bar color changes: green (above 8s) → yellow (5-8s) → red (below 5s)<hr>
•Instant correct / wrong answer highlighting after each selection<hr>
•Score tracking throughout the quiz session<hr>
•Automatic question advancement with 1.2-second delay after answer<hr>
•Result screen with score circle, motivational message, and stat breakdown<hr>
•Persistent leaderboard using SharedPreferences (data survives app restarts)<hr>
•Top 10 scores sorted by highest score and stored as JSON<hr>
•Dynamic leaderboard list built programmatically using LayoutInflater<hr>
•Dark theme UI with custom drawable backgrounds for cards, badges, and circles<hr>
•Full Activity-based navigation using Android Intents<hr>

4.  Project File Structure<hr>

File	Purpose<hr>
Question.java	Data model for a quiz question<hr>
QuizData.java	All 20 questions across 4 categories<hr>
ScoreManager.java	Save & load scores via SharedPreferences<hr>
HomeActivity.java	Category selection screen<hr>
QuizActivity.java	Quiz gameplay with timer<hr>
ResultActivity.java	Score result & stats screen<hr>
LeaderboardActivity.java	Top 10 scores screen<hr>
activity_home.xml	Layout for Home screen<hr>
activity_quiz.xml	Layout for Quiz screen<hr>
activity_result.xml	Layout for Result screen<hr>
activity_leaderboard.xml	Layout for Leaderboard screen<hr>
item_leaderboard.xml	Single row layout for leaderboard list<hr>
AndroidManifest.xml	App config, activity declarations<hr>
styles.xml	Dark theme and color configuration<hr>

5.  Technologies Used<hr>

Technology / Component	How I Used It<hr>
Java	Core programming language<hr>
Android Studio	IDE for development and running the app<hr>
XML Layouts	Designing all 4 screen UIs<hr>
Android Activities	Each screen is a separate Activity<hr>
Intents	Navigating between screens and passing data<hr>
CountDownTimer	15-second countdown per question<hr>
SharedPreferences	Saving leaderboard scores persistently<hr>
JSON (org.json)	Storing score data as structured JSON<hr>

6.  How to Run the Project<hr>

Requirements:<hr>
•Android Studio (latest version)<hr>
•Android SDK API 21 or higher<hr>
•An Android emulator or physical Android device<hr>

Steps:<hr>
1.Open Android Studio and create a new Empty Activity project<hr>
2.Set the package name to: com.quizapp<hr>
3.Copy all .java files into app/src/main/java/com/quizapp/<hr>
4.Copy all XML layout files into app/src/main/res/layout/<hr>
5.Copy drawable XML files into app/src/main/res/drawable/<hr>
6.Replace AndroidManifest.xml and res/values/styles.xml<hr>
7.Click the Run button (green triangle) in Android Studio<hr>
CardView	Category selection cards on Home screen<hr>
LayoutInflater	Dynamically building leaderboard rows<hr>
Drawable XML	Custom backgrounds for UI elements<hr>
