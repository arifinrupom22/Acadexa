# Acadexa – Smart University Management System (ACADEXA)

A modern Java Swing desktop application for managing the academic and administrative activities of the **Acadexa (Acadexa)**.

This project is designed as a **university OOP course project** — it demonstrates every core Java OOP concept in a clean, well-organized, and easy-to-explain codebase suitable for presentation and viva.

---

## 📌 Login Credentials

| Role    | User ID  | Password    |
|---------|----------|-------------|
| Admin   | `admin`  | `admin123`  |
| Student | `2023001`| `student123`|
| Teacher | `T001`   | `teacher123`|

> The application opens on a premium **Acadexa university-website landing page** (top bar with live clock, sticky header, navigation bar, animated hero slider, notices, news & events, about, departments, statistics, director message, upcoming events, campus gallery, student services, and footer).
>
> Student / Teacher / Admin access is available through the animated **PORTAL** dropdown in the navigation bar (and footer portal links). Choose a portal, then log in with the matching credentials.

---

## 📁 Project Structure

```
ACADEXA/
├── src/
│   ├── main/Main.java              → Application entry point + sample data
│   ├── model/                      → Data classes (Person, Student, Teacher, ...)
│   ├── service/                    → Business logic layer (StudentService, ...)
│   ├── storage/FileManager.java    → Serialization + file I/O
│   ├── exception/                  → 8 custom exception classes
│   ├── ui/                         → Swing GUI (LoginFrame, MainDashboard, panels)
│   └── util/                       → Theme, AnimationUtil, Validator
└── data/                           → Auto-created; stores .dat files
```

### Data Files (created automatically on first run)
`Student.dat`, `Teacher.dat`, `Department.dat`, `Course.dat`, `Batch.dat`, `Routine.dat`, `Room.dat`, `Notice.dat`, `Attendance.dat`, `Result.dat`, `HelpingRequest.dat`

---

## 🚀 Setup & Run Instructions

### Option 1: NetBeans (recommended)
1. Open NetBeans → **File → Open Project** → select the `ACADEXA` folder.
2. The project is a plain Java project — run it directly via **Run → Run Project** (or press **F6**).
3. Main class: `main.Main`.

### Option 2: IntelliJ IDEA
1. **File → Open** → select the `ACADEXA` folder.
2. Mark `src` as **Sources Root** (right-click → Mark Directory as).
3. Open `src/main/Main.java` → click the green ▶ button.

### Option 3: Eclipse
1. **File → Import → General → Existing Projects into Workspace** → select `ACADEXA`.
2. Right-click `Main.java` → **Run As → Java Application**.

### Option 4: Command Line (JDK 8+)
```bash
cd ACADEXA
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out main.Main
```

> **No database, no internet, no external libraries** — only standard Java (Swing + serialization).

---

## 🎨 Module Overview

| Module | Purpose |
|--------|---------|
| **Landing Page** | University-website home with hero slider, notices, events, gallery — portal access via PORTAL dropdown |
| **Login** | Role-fixed login pages, custom `InvalidLoginException` handling |
| **Dashboard** | Animated summary cards (students, teachers, rooms, notices...) |
| **Student Management** | Full CRUD, JTable, duplicate-ID prevention |
| **Teacher Management** | Full CRUD, salary/email/phone validation |
| **Department Management** | The 5 departments with live statistics |
| **Batch Management** | Batch CRUD + theory/lab sections |
| **Batch CC Management** | Assign/remove CC-1 and CC-2 per batch |
| **Course Management** | Course CRUD, credit validation, teacher assignment |
| **Routine Management** | Timetable with **Smart Validation Engine** (room/teacher/batch conflict detection) |
| **Smart Room Management** | Room CRUD, status indicators, availability |
| **Attendance** | Mark/update attendance, percentage + progress bar |
| **Result Management** | Marks → grade → GPA → CGPA |
| **Notice Board** | Publish/edit/delete notices, "NEW" badge |
| **Helping Zone** | Student support requests with status tracking |
| **Reports** | 9 report types, print preview, export to `.txt` |

---

## 🔬 OOP Concept Mapping

| OOP Concept | Where It Is Demonstrated |
|-------------|--------------------------|
| **Class & Object** | `model/` package — every entity is a class; many objects created in `Main.java` |
| **Single Class / Single Object** | `University` class in `Main.java` — one instance |
| **Single Class / Multiple Objects** | `Student student1, student2, student3` in `Main.initializeSampleData()` |
| **Constructor** | Default + parameterized + overloaded constructors in `Person`, `Student`, etc. |
| **Methods** | All service classes — e.g. `addStudent()`, `calculateGPA()` |
| **Access Modifiers** | `private` fields, `public` getters/setters, `protected` in `Person`, package-private defaults |
| **Inheritance** | `Student`, `Teacher`, `Admin` extend abstract `Person` |
| **Polymorphism** | Overriding `getRole()` / `showDashboard()`; `Person person = new Student()` |
| **Abstraction** | Abstract class `Person` with abstract methods |
| **Encapsulation** | Private fields + public getters/setters with validation |
| **Call by Value** | `changeSemester(int)`-style primitives in comments/docs |
| **Object Reference** | `updateStudentName(Student s, ...)` — object state persists (pass-by-value of reference) |
| **Exception Handling** | `try/catch/finally/throw/throws` + 8 custom exceptions |
| **ArrayList Collections** | All data managed in `ArrayList<T>` |
| **File Handling** | Java serialization via `FileManager` (`saveToFile`/`loadFromFile`) |

### Custom Exceptions
`InvalidLoginException`, `DuplicateStudentException`, `DuplicateTeacherException`, `InvalidInputException`, `RoomConflictException`, `TeacherConflictException`, `BatchConflictException`, `InvalidScheduleException`

---

## 🧩 Class Relationship Diagram

```
                    ┌───────────────┐
                    │   Person      │  (abstract)
                    │ (id, name...) │
                    └──────┬────────┘
          ┌───────────────┼───────────────┐
          ▼               ▼               ▼
      ┌────────┐     ┌──────────┐    ┌────────┐
      │ Student │     │ Teacher  │    │ Admin  │
      └────────┘     └──────────┘    └────────┘

Services (business logic) ──use──▶ model classes
    ▼
FileManager ◀──(save/load .dat files)──▶ data/ folder
```

---

## 🎓 Viva Preparation (Quick Q&A)

**Q1. Why do you use `ArrayList` instead of arrays?**
`ArrayList` is resizable, supports generics, and provides ready-made methods (`add`, `remove`, `stream`) — ideal for dynamic student/teacher records.

**Q2. How is runtime polymorphism shown?**
`Person p; p = new Student(); p.getRole();` returns `"Student"`; reassign to `new Teacher()` and it returns `"Teacher"` — the method chosen at runtime.

**Q3. Is Java "call by reference"?**
No. Java is **always call by value**. For objects, the *reference value* is copied — so method changes to the object's state are visible outside, but reassigning the parameter does not affect the caller.

**Q4. How does the Smart Validation Engine work?**
`RoutineService.addRoutine()` compares day + overlapping time ranges against existing entries and throws `RoomConflictException`, `TeacherConflictException`, or `BatchConflictException` before saving.

**Q5. How is data persisted without a database?**
Every model implements `Serializable`; `FileManager` writes the `ArrayList` to a `.dat` file with `ObjectOutputStream` and reads it back with `ObjectInputStream`. Missing/corrupt files are handled without crashing.

**Q6. How do you prevent duplicate student IDs?**
`StudentService.addStudent()` scans the list and throws `DuplicateStudentException` if the ID already exists.

---

*Developed for the OOP course — Acadexa (Acadexa).*
