# Java Image Album Manager

An object-oriented Java application for managing image records, searching image collections and browsing albums. The project contains a console-based implementation and an enhanced graphical console version.

## Overview

The application maintains image metadata in memory and provides menu-driven interaction for adding records, searching by ID or title and browsing collections. The underlying model also supports filtering by image type and date range.

The two implementations show the progression from a text-based interface to richer image display while preserving a similar object-oriented model.

## Technology stack

- Java 17
- Object-oriented programming
- Java Collections (ArrayList)
- Java time API (LocalDate)
- Swing ImageIcon, AWT styling and a portable Swing console for Part 2

## Key features

- Add image records with an ID, title, description, type, date and thumbnail reference.
- Search for an image by unique identifier or a matching title.
- Filter records by image type or inclusive date range at the model level.
- Browse an image album using first, next, previous and indexed access.
- Display all registered images and handle empty or missing search results.
- Present sample image thumbnails in the enhanced graphical console version.

Records are maintained in memory; the application does not provide persistent database storage or image upload to a server.

## Class responsibilities

| Class | Responsibility |
| --- | --- |
| ImageRecord | Represents metadata for an individual image |
| ImageType | Enum of supported image categories |
| ImageAlbum | Manages ordered image records and navigation |
| ImageManager | Adds records and performs searches and filtering |
| ImageTester | Provides sample records for demonstrations |
| Menu | Displays choices and handles menu input |
| QUBImages (Part 1) | Console application entry point |
| QUBMediaImages (Part 2) | Enhanced graphical console entry point |

```mermaid
classDiagram
    ImageManager --> ImageAlbum
    ImageAlbum "1" o-- "*" ImageRecord
    ImageRecord --> ImageType
    QUBImages --> Menu
    QUBImages --> ImageManager
    QUBMediaImages --> Menu
    QUBMediaImages --> ImageManager
```

The diagram represents the shared design used in the two separate Java packages.

## Project structure

```text
Java-Image-Album-Manager/
├── src/
│   ├── part01/           # Text-based application
│   └── part02/           # Graphical console application
├── Images/
│   └── Images/           # Generic demo thumbnail assets
└── README.md
```

## Getting started

### Part 1 — Console application

Install JDK 17 or newer. From the repository root, open Git Bash or a Bash-compatible terminal:

```bash
mkdir -p out
javac -d out src/part01/*.java
java -cp out part01.QUBImages
```

The main menu offers Add Image, Search, Display All and Exit. Sample data supplied by ImageTester enables exploration of the application.

### Part 2 — Graphical console application

The original version depended on a course-specific console JAR which was not included in the archive. The portfolio adaptation adds `PortfolioConsole.java`, a small Swing text-and-image interface using only the JDK. Compile and run it from the root:

```bash
mkdir -p out
javac -d out src/part02/*.java
java -cp out part02.QUBMediaImages
```

A graphical desktop is required. The image display resolves thumbnail filenames within `Images/Images/`. Original third-party imagery has been replaced by simple illustrative thumbnails, with generic sample titles where appropriate.

The portfolio preparation also fixes early termination and shared state in search results, duplicate IDs when adding records, and menu input sharing between scanners. These are documented portability and correctness edits, not claims about the original coursework submission.

Both packages were compiled targeting Java 17, and the Part 1 console search flow and independent data-model searches were smoke-tested. Part 2 graphical interaction was not exercised in this headless environment.

## Engineering skills demonstrated

- Class design, encapsulation and enums.
- Separation of data models, search logic and interfaces.
- Collection management, searching and ordered navigation.
- User input, menu control and handling absent results.
- Extending a console application with graphical image presentation.

## Future improvements

- Introduce automated tests for model and navigation operations.
- Add image importing and richer metadata validation.
- Add persistent storage and editing/deletion functionality.
- Add a portable Maven or Gradle build and a more complete graphical interface.

**Project context:** University object-oriented programming coursework. The portfolio adaptation excludes the unavailable course library and uses generic demo thumbnails.
