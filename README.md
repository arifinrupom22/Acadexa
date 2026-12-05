<div align="center">
  <img src="photos/acadexa_logo.jpg" alt="Acadexa — Smart University Management System" width="620" />

  <h1>Acadexa</h1>
  <p><strong>A connected campus experience with a university website and a Java Swing management system.</strong></p>

  <a href="https://acadexa-university.netlify.app"><img src="https://img.shields.io/badge/Live%20Website-Visit%20Acadexa-0A8A4D?style=for-the-badge" alt="Visit the live website" /></a>
  <a href="https://github.com/arifinrupom22/Acadexa"><img src="https://img.shields.io/badge/GitHub-View%20Repository-172B4D?style=for-the-badge&logo=github" alt="View the GitHub repository" /></a>

  <p><sub>Built as a university OOP project · Java · Swing · HTML · CSS · JavaScript</sub></p>
</div>

---

## Welcome to Acadexa

Acadexa brings a university's public campus experience and day-to-day academic management into one project. Explore the responsive website, or run the Java desktop application to manage student, teacher, course, class, attendance, result, and campus information.

<p align="center">
  <img src="photos/hero-1.jpg" alt="Acadexa campus" width="100%" />
</p>

## Explore

| Destination | What you can do |
| --- | --- |
| [Live website](https://acadexa-university.netlify.app) | Browse the Acadexa campus website and its public information. |
| [GitHub repository](https://github.com/arifinrupom22/Acadexa) | Browse the source code and project files. |

## What's inside

### Campus website

- Responsive university landing page with an animated hero slider and campus photos
- About, department, faculty, and director information
- Notices, news, events, campus gallery, and student services
- Portal entry points for student, teacher, and admin access

### University management system

| Area | Capabilities |
| --- | --- |
| People & departments | Student and teacher records, department details, validation, and duplicate ID checks |
| Academic setup | Courses, batches, class sections, and teacher assignments |
| Campus operations | Room availability and routine scheduling with room, teacher, and batch conflict checks |
| Student services | Attendance, results, notices, and student help requests |
| Reports | Nine report types, print preview, and text export |
| Data storage | Local Java serialization files; no database required |

## Demo access

Use these sample credentials in the Java desktop application:

| Role | User ID | Password |
| --- | --- | --- |
| Admin | `admin` | `admin123` |
| Student | `CS 2405006` | `123456@#` |
| Teacher | `T001` | `teacher123` |

> These are demo credentials for the sample project. The student and teacher accounts are loaded from the sample data on first run.

## Run locally

### Open the website

The website is the root `index.html` file. Open it in a browser, or start the included Node.js preview server from the project folder:

```bash
node server.js
```

Then visit [http://localhost:8080](http://localhost:8080). Node.js is only needed for the local preview server; the deployed website is available at [acadexa-university.netlify.app](https://acadexa-university.netlify.app).

### Run the Java desktop app

You will need JDK 8 or later. From the project folder, compile the Java source files and launch `main.Main`.

**Windows PowerShell**

```powershell
New-Item -ItemType Directory -Force out
$sources = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $sources
java -cp out main.Main
```

**macOS / Linux**

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out main.Main
```

The app creates its `.dat` sample data files in `data/` on first run. It uses standard Java Swing and serialization, with no third-party Java libraries or database.

## Project layout

```text
Acadexa/
├── index.html              # Public university website
├── server.js               # Lightweight local website preview server
├── photos/                 # Logo, campus photos, and hero slider images
├── src/
│   ├── main/                # Java application entry point and sample data
│   ├── model/               # Students, teachers, courses, rooms, and other entities
│   ├── service/             # Authentication and business logic
│   ├── storage/             # File serialization and persistence
│   ├── exception/           # Custom validation and scheduling exceptions
│   ├── ui/                  # Swing pages, dashboard, and management panels
│   └── util/                 # Theme, animation, and validation helpers
├── data/                    # Serialized .dat files created at runtime
└── README.md
```

## Object-oriented programming

The Java application demonstrates core OOP concepts through its domain model and service layers:

- **Encapsulation and abstraction:** private model fields and the abstract `Person` class
- **Inheritance and polymorphism:** `Student`, `Teacher`, and `Admin` extend `Person`
- **Collections and persistence:** `ArrayList` data stored with Java object serialization
- **Validation and exceptions:** custom exceptions for invalid input, duplicate records, and timetable conflicts
- **Separation of concerns:** model, service, storage, UI, and utility packages

## Built with

`Java` · `Java Swing` · `HTML` · `CSS` · `JavaScript` · `Node.js` (local preview server)

---

<div align="center">
  <sub>Acadexa · Smart University Management System</sub><br />
  <a href="https://acadexa-university.netlify.app">Live website</a> ·
  <a href="https://github.com/arifinrupom22/Acadexa">Source code</a>
</div>
