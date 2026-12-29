# DocuFlow

[![Tests](https://github.com/Jaffer-29/Docuflow-IDMS/actions/workflows/tests.yml/badge.svg)](https://github.com/Jaffer-29/Docuflow-IDMS/actions/workflows/tests.yml) ![Java 21](https://img.shields.io/badge/Java-21-E76F00) ![JavaFX 21](https://img.shields.io/badge/JavaFX-21-0284C7)

A JavaFX desktop app that reads PDFs and compresses files with a Huffman algorithm written from scratch.

![Home screen](docs/Screenshots/Home.png)

## Features

- **Read PDFs** as page images or as extracted text
- **Compress and restore any file**, with before and after sizes
- **Keeps the file type:** `report.pdf` becomes `report.pdf.huff`, then `report.pdf` again
- **Drag and drop** to choose a file

| Reading a PDF | Compressing a file |
|---|---|
| ![PDF reader](docs/Screenshots/PDF%20Image%20View.jpeg) | ![Compression result](docs/Screenshots/Compress%20Result.jpeg) |

## Architecture

![Architecture diagram](docs/UML%20Diagrams/Architecture%20Diagram.png)

More diagrams: [classes](docs/UML%20Diagrams/Class%20Diagram.png), [compressing a file](docs/UML%20Diagrams/Compression%20SD.png), [reading a PDF](docs/UML%20Diagrams/PDF%20SD.png)

## How compression works

1. Count how often each byte appears in the file.
2. Join the two rarest nodes again and again until one tree is left.
3. Give common bytes short codes and rare bytes long ones.
4. Save the counts and the packed bits, so the file can be rebuilt exactly.

It works best on text. PDFs, images and ZIPs are already compressed, so they barely shrink.

## Data structures used

| Structure | Where |
|---|---|
| Priority queue and binary tree | Building the Huffman codes |
| Stack | Back navigation between screens |

## Run

You need JDK 21. The Maven wrapper in the repo downloads everything else.

```bash
git clone https://github.com/Jaffer-29/Docuflow-IDMS.git
cd Docuflow-IDMS
./mvnw clean javafx:run
```

On Windows, use `.\mvnw.cmd clean javafx:run` instead.

Scripts for building a Windows or Linux installer are in [`packaging`](packaging).

## Tests

[`HuffmanCompressorTest.java`](src/test/java/ds/comsats/idms/idms/compression/HuffmanCompressorTest.java) has 7 JUnit tests for the compression code.

| What is tested | Expected result |
|---|---|
| Normal text | Gets smaller and is restored exactly |
| Random data, an empty file, one repeated letter | Restored exactly |
| A file DocuFlow never compressed | Rejected |
| A compressed file with its end cut off | Rejected |
| File names | `report.pdf.huff` becomes `report.pdf` again |

```bash
./mvnw test
```

To test by hand, use the sample files in [`Test Files`](Test%20Files) and follow [`How to Test.txt`](Test%20Files/How%20to%20Test.txt).

## Authors

Muhammad Jaffer and Saif ul Hassan. Data Structures semester project, COMSATS University Islamabad, Abbottabad Campus, Spring 2026.
