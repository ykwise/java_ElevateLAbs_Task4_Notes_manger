# Task 4: Java File I/O – Notes App

This is a solution for the **Java Developer Internship Task 4** from Elevate Labs. The objective is to create a simple, text-based notes manager using Java to demonstrate understanding of file input/output (I/O) and exception handling.

## ✨ Features

* **View Notes**: Reads all saved notes from a `notes.txt` file and displays them in the console.
* **Add Notes**: Prompts the user to enter a new note and appends it to `notes.txt`, preserving all existing notes.
* **Persistent Storage**: Notes are saved to a file, so they are not lost when the application is closed.
* **User-Friendly CLI**: A simple command-line interface guides the user through the available options.

## 🛠️ Tools & Concepts

* **Language**: Java
* **Core Concepts**:
    * **File I/O**: Used `FileReader`, `FileWriter`, `BufferedReader`, and `PrintWriter` for efficient file handling.
    * **Exception Handling**: Implemented `try-catch` blocks for `IOException` and used the `try-with-resources` statement to manage resources automatically.
    * **User Input**: Utilized the `Scanner` class to handle console input.

## 🚀 How to Run

1.  **Clone the repository:**
    ```sh
    git clone <https://github.com/ykwise/java_ElevateLAbs_Task4_Notes_manger>
    cd NotesApp
    ```

2.  **Compile the Java code:**
    Open your terminal in the project directory and run the Java compiler.
    ```sh
    javac NotesApp.java
    ```

3.  **Run the application:**
    Execute the compiled code.
    ```sh
    java NotesApp
    ```

## 📸 Screenshots

Here is a quick demonstration of the application in action.

**1. Main Menu**
![Main Menu](./screenshots/menu.png)

**2. Adding a New Note**
![Adding a Note](./screenshots/add_note.png)

**3. Viewing All Notes**
![Viewing Notes](./screenshots/view_notes.png)