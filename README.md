# 📝 Exam - Online Examination System

A robust and secure Android application designed to facilitate online examinations. Built using Java and Firebase, the platform supports distinct workflows for **Admins** (to manage subjects and question banks) and **Students** (to register, take timed exams, and track their test history).

---

## 🚀 Features

### 🔑 Authentication & Profiles
*   **Secure Authentication:** Integrated email/password login for Admins, and enrollment-based authentication for Students.
*   **Student Registration:** Allows students to register with their name, enrollment number, password, and profile picture (stored securely in Firebase Storage).
*   **User Profiles:** Dedicated profile views showing student details.

### 👑 Admin Management
*   **Subject Creation & Control:** Admin can create subjects with custom codes, specified exam durations, and scheduled Start/End times.
*   **Question Bank Management:** Add Multiple Choice Questions (MCQs) to specific subjects with four options and set the correct answer.
*   **Subject Editing:** Easily modify or close subjects/exams.
*   **Report Review:** Monitor and review reports/requests submitted by students.

### 🎓 Student Exam Flow
*   **Test Scheduling:** Access available exams only during their designated window (enforced by start/end times).
*   **Interactive Test Runner:** Students can take tests with a live timer showing remaining duration.
*   **Instant Grading:** Automatic evaluation upon completion, rendering test scores (Total, Correct, and Wrong answers) instantly.
*   **Test History:** Students can track their performance over time via a historical log of their attempted tests.
*   **Feedback/Support System:** Students can submit support requests or reports along with screenshot attachments.

---

## 🛠️ Tech Stack
*   **Development Platform:** Android Studio
*   **Programming Language:** Java
*   **Backend Database:** Firebase Realtime Database
*   **Storage Service:** Firebase Storage
*   **Authentication Service:** Firebase Auth
*   **Build System:** Gradle (Kotlin DSL)

---

## 📸 Application Screenshots

### User Registration & Test Setup
| **Student Registration** | **Add Subject (Admin)** | **Add Question (Admin)** |
|:---:|:---:|:---:|
| <img src="screenshots/student_register.png" width="220" alt="Student Registration"/> | <img src="screenshots/add_subject.png" width="220" alt="Add Subject"/> | <img src="screenshots/add_question.png" width="220" alt="Add Question"/> |

### Exam Running & Results
| **Subject List (Admin)** | **Subject Actions (Admin)** | **Test Results (Student)** |
|:---:|:---:|:---:|
| <img src="screenshots/subject_details.png" width="220" alt="Subject List"/> | <img src="screenshots/subject_actions.png" width="220" alt="Subject Actions"/> | <img src="screenshots/test_results.png" width="220" alt="Test Results"/> |

### Support/Feedback
| **Submit Request** |
|:---:|
| <img src="screenshots/submit_request.png" width="220" alt="Submit Request"/> |

---

## ⚙️ Setup & Configuration

To run this application locally, you will need to hook it up to your own Firebase project.

### 1. Set Up Firebase
1.  Go to the [Firebase Console](https://console.firebase.google.com/).
2.  Create a new Firebase project (e.g., `Online-Exam-System`).
3.  Add an **Android app** to the project. Use the package name:
    *   `com.example.exam` (or your customized package name if refactored).
4.  Enable the following Firebase services in the console:
    *   **Firebase Authentication:** Enable Email/Password provider.
    *   **Firebase Realtime Database:** Set rules to allow read/write access (suitably authenticated).
    *   **Firebase Storage:** Setup folders for profile pictures and report attachments.

### 2. Configure API Keys in `google-services.json`
For security reasons, the original Firebase API keys have been removed from the repository. You must add yours to build and run the app:
1.  Download the `google-services.json` file generated for your Android app from the Firebase Console.
2.  Alternatively, open `app/google-services.json` and replace the placeholder value `"YOUR_FIREBASE_API_KEY"` with your project's Web API key:
    ```json
    "api_key": [
      {
        "current_key": "YOUR_FIREBASE_API_KEY"
      }
    ]
    ```

### 3. Build & Run
1.  Clone the repository:
    ```bash
    git clone https://github.com/Kalpak24/Exam.git
    ```
2.  Open the project folder in **Android Studio**.
3.  Sync Gradle dependencies.
4.  Select a virtual device (Emulator) or connect a physical Android device and click **Run**.
