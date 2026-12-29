# DocuFlow

A JavaFX desktop app that reads PDFs and compresses files with a Huffman algorithm written from scratch.

![Home screen](docs/screenshots/home.png)

## Features

- **Read PDFs** as page images or as extracted text
- **Compress and restore files**, with before and after sizes
- **Drag and drop** to choose a file

| Reading a PDF | Compressing a file |
|---|---|
| ![PDF reader](docs/screenshots/pdf-image-view.jpeg) | ![Compression result](docs/screenshots/compress-result.jpeg) |

## Architecture

![Architecture diagram](docs/diagrams/architecture.png)

More diagrams: [classes](docs/diagrams/class-diagram.png), [compressing a file](docs/diagrams/compression-sequence.png), [reading a PDF](docs/diagrams/pdf-reader-sequence.png)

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

## Authors

Muhammad Jaffer and Saif ul Hassan. Data Structures semester project, COMSATS University Islamabad, Abbottabad Campus, Spring 2026.
