# DocuFlow

[![Tests](https://github.com/Jaffer-29/Docuflow-IDMS/actions/workflows/tests.yml/badge.svg)](https://github.com/Jaffer-29/Docuflow-IDMS/actions/workflows/tests.yml) ![Java 21](https://img.shields.io/badge/Java-21-E76F00) ![JavaFX 21](https://img.shields.io/badge/JavaFX-21-0284C7)

A JavaFX desktop app that reads PDFs and compresses files. The Huffman compression is written from scratch, without a compression library.

![Home screen](docs/Screenshots/Home.png)

## Features

- **Read PDFs** as page images or as extracted text
- **Compress and restore any file**, with before and after sizes
- **Keeps the file type:** `report.pdf` becomes `report.pdf.huff`, then `report.pdf` again
- **Drag and drop** to choose a file

| Reading a PDF | Compressing a file |
|---|---|
| ![PDF reader](docs/Screenshots/PDF%20Image%20View.jpeg) | ![Compression result](docs/Screenshots/Compress%20Result.jpeg) |

## How compression works

Normal text uses 8 bits for every letter. Huffman coding gives common letters shorter codes. For the word `banana`:

| Letter | Times used | Code |
|---|---|---|
| a | 3 | `0` |
| n | 2 | `11` |
| b | 1 | `10` |

`banana` becomes `10 0 11 0 11 0`, which is **9 bits instead of 48**.

To find the codes, the app keeps joining the two rarest letters until one tree is left. It saves the letter counts with the file, so the text can be rebuilt exactly.

## Results

| Sample file | Before | After | Size left |
|---|---|---|---|
| Repeated Text.txt | 20,000 bytes | 10,518 bytes | 53% |
| Student Records.txt | 5,270 bytes | 3,194 bytes | 61% |
| Sample Notes.txt | 1,617 bytes | 1,218 bytes | 75% |

It works best on text. PDFs, images and ZIPs are already compressed, so they barely shrink. Very small files can grow, because the letter counts take space too.

## Architecture

![Architecture diagram](docs/UML%20Diagrams/Architecture%20Diagram.png)

More diagrams: [classes](docs/UML%20Diagrams/Class%20Diagram.png), [compressing a file](docs/UML%20Diagrams/Compression%20SD.png), [reading a PDF](docs/UML%20Diagrams/PDF%20SD.png)

| Data structure | Used for |
|---|---|
| Priority queue | Finding the two rarest nodes |
| Binary tree | Building the Huffman codes |
| Stack | The Back button |

## Run

You need JDK 21. The Maven wrapper in the repo downloads everything else.

```bash
git clone https://github.com/Jaffer-29/Docuflow-IDMS.git
cd Docuflow-IDMS
./mvnw clean javafx:run
```

On Windows, use `.\mvnw.cmd clean javafx:run` instead. Scripts for building an installer are in [`packaging`](packaging).

## Tests

7 JUnit tests check that restored files match the originals exactly, and that wrong or damaged files are rejected. GitHub runs them on every push.

```bash
./mvnw test
```

To test by hand, follow [`How to Test.txt`](Test%20Files/How%20to%20Test.txt) with the files in [`Test Files`](Test%20Files).

## Authors

**Muhammad Jaffer** and **Saif ul Hassan**. Data Structures semester project, COMSATS University Islamabad, Abbottabad Campus, Spring 2026.
