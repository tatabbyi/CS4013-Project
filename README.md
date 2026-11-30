# UL Student Records System (CS4013)

A command line student records system for the University of Limerick, written in Java.
It stores programmes, modules, students and results in CSV files, calculates QCA,
prints transcripts and reviews student progression, following the UL Handbook of
Academic Regulations and Procedures 2026/27.

## How we planned it

At the start the spec was hard to keep in our heads, so we drew the whole system out as
boxes, one for each feature, with what each part needs to store or do. It isn't any official
diagram style, just a way to see how the parts connect. Each of us then picked the parts we
would build.

![Our first plan of the system](docs/initial-plan.png)

## How to run

You need Java 11 or newer.

Open the `CS4013-Project` folder (not `src`) and run `RecordsSystemUL/RecordSystemMain.java`.
The CSV paths in the code (`src/Data/...`) are relative to the project folder, so it has
to be run from there.

From a terminal, inside the `CS4013-Project` folder:

```
javac -d out src/RecordsSystemUL/*.java
java -cp out RecordsSystemUL.RecordSystemMain
```

## Using the system

At the start you choose who you are:

| Role | What they can do |
|---|---|
| S) Student | Enters their student ID once, then can only see their own transcript, QCA and repeat decisions |
| F) Faculty | Full menu: look up any student's transcript, record results, manage programmes and modules |
| D) Department | Everything faculty can do, plus the exam board |

Main menu options:

| Option | What it does |
|---|---|
| S | Students: add students |
| P | Programmes: view all, search and edit (intake, entry requirement), add a new programme |
| M | Modules: view, add, edit |
| R | Register a student on a programme |
| RR | Record results: view all results, record a letter grade |
| A | Admin grades: view, record (EX, R, RE, X, Y, W, I) |
| Q | QCA: overall (cumulative) QCA, then the year and semester QCAs for a chosen year |
| T | Transcript |
| RD | Repeat decisions for a student and year |
| PS | Progression status |
| B | Exam board (department only): lists students on a programme and flags anyone below the minimum standard |
| E | Exit, saves the data back to the CSV files |

## Data files

All data is in `src/Data`. Fields are separated by commas, so values can't contain commas.

| File | Columns |
|---|---|
| `programme.csv` | name, length (years), module codes (separated by `;`), intake, co-op (0 = none, 1 = 2nd year, 2 = 3rd year), NFQ level, type (taught or research), department, requirement (CAO points for undergraduate, degree level for postgraduate) |
| `modules.csv` | code, name, credits, length (semesters), department, can be repeated (true/false), prerequisite codes (separated by `;`) |
| `studentfiles.csv` | first name, surname, date of birth, address, phone, ID, status, points, previous degree, programme, module |
| `result.csv` | student ID, module code, grade, year, semester (1 = autumn, 2 = spring) |

The programmes in `programme.csv` are real UL programmes (codes, names, length, NFQ level,
co-op, first year modules and 2026 CAO points come from ul.ie course pages). The intake
numbers are sample data.

## Design

- **Inheritance:** `Programme` is abstract with two subclasses, `Undergraduate` and `Postgraduate`.
  `Grade` has two subclasses, `LetterGrade` and `AdminGrade`.
- **Polymorphism:** `meetsRequirements()` and `setRequirements()` work differently for
  undergraduate (CAO points) and postgraduate (degree level) programmes, so the menu can call
  them on any programme. Grades answer `hasQPV()`, `getQPV()` and `awardsCredits()` in their own way.
- **Abstraction:** `Programme` and `Grade` define what every programme or grade must do without
  saying how.
- **Encapsulation:** fields are private and accessed through getters and setters.
- **Composition:** a `ModuleResult` has a `Module` and a `Grade`. `QCACalculation`,
  `GenerateTranscript` and `RepeatDecisions` are given a list of results, so they don't depend on
  where results are stored.
- `RecordMenu` is the command line interface. It creates one of each list (programmes, modules,
  students, results) so everything shares the same data.

### UML class diagram

![UML class diagram](docs/uml.drawio.png)

### CRC cards

![CRC cards](docs/crc-cards.drawio.png)

## Assumptions

QCA, transcripts and programmes:

- QCA follows the handbook (3.3.1): total QCS / (attempted hours - non-quality hours), with
  QCS = QPV x credits and QPVs from Table 2.1. Grades with no QPV (P, N, EX, I and so on) are left out.
- The semester factor is 1.0 for every semester (the handbook weights some years differently).
  Residual QCA is not included.
- Year QCA adds up both semesters instead of averaging them. It isn't a handbook term, it was
  added because the spec asks for QCA per year.
- Undergraduate entry is based on CAO points. Postgraduate entry is a level 8 degree (the 2:2
  grade isn't checked), and a student's previous degree is stored as its NFQ level.
- Level 9 and above is treated as postgraduate, so integrated master's programmes (like LM173)
  aren't supported.
- The exam board flags a year QCA under 2.00. The handbook (1.5.3) uses the cumulative QCA with
  full credits.
- Repeat decisions: a fail is F or NG (D1 still gets credits so it isn't counted). The C3 cap on
  repeat grades (3.2.6.1) isn't modelled.
- The user role is chosen at the start. There are no passwords.

## Sources

- [UL Handbook of Academic Regulations and Procedures 2026/27](https://ul.ie/gaeilge/media/62846/download)
- UL undergraduate and postgraduate course pages on [ul.ie](https://www.ul.ie/study) (for `programme.csv`)

## Team

| Member | Parts |
|---|---|
| Rachel Keaveney 24430188| Programmes (undergraduate/postgraduate), QCA, transcript, user roles, exam board, repeat decisions |
| Elizabeth Schmidt 25452134| Modules, module results, letter and admin grades, recording results |
|Megan Fondja Ntoukam 25478095| Students, registering students on programmes, progression status |
