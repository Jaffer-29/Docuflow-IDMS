package ds.comsats.idms.idms.compression;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HuffmanCompressorTest {

    @TempDir
    Path folder;

    private Path compress(byte[] data) throws IOException {
        Path input = folder.resolve("input");
        Path compressed = folder.resolve("input.huff");
        Files.write(input, data);
        HuffmanCompressor.compress(input.toString(), compressed.toString());
        return compressed;
    }

    private byte[] restore(Path compressed) throws IOException {
        Path restored = folder.resolve("restored");
        HuffmanCompressor.decompress(compressed.toString(), restored.toString());
        return Files.readAllBytes(restored);
    }

    @Test
    void textComesBackUnchangedAndSmaller() throws IOException {
        byte[] text = "the quick brown fox jumps over the lazy dog. ".repeat(200).getBytes(StandardCharsets.UTF_8);
        Path compressed = compress(text);
        assertArrayEquals(text, restore(compressed));
        assertTrue(Files.size(compressed) < text.length);
    }

    @Test
    void everyByteValueComesBackUnchanged() throws IOException {
        byte[] data = new byte[50_000];
        new Random(1).nextBytes(data);
        assertArrayEquals(data, restore(compress(data)));
    }

    @Test
    void emptyFileWorks() throws IOException {
        assertArrayEquals(new byte[0], restore(compress(new byte[0])));
    }

    @Test
    void fileWithOneRepeatedByteWorks() throws IOException {
        byte[] data = "aaaaaaaa".getBytes(StandardCharsets.UTF_8);
        assertArrayEquals(data, restore(compress(data)));
    }

    @Test
    void fileThatWasNeverCompressedIsRejected() throws IOException {
        Path pdf = folder.resolve("report.pdf");
        Files.write(pdf, "%PDF-1.7 this is not a compressed file".getBytes(StandardCharsets.UTF_8));
        assertThrows(IOException.class, () -> restore(pdf));
    }

    @Test
    void cutOffFileIsRejected() throws IOException {
        Path compressed = compress("hello huffman ".repeat(50).getBytes(StandardCharsets.UTF_8));
        byte[] bytes = Files.readAllBytes(compressed);
        Files.write(compressed, Arrays.copyOf(bytes, bytes.length - 10));
        assertThrows(IOException.class, () -> restore(compressed));
    }

    @Test
    void savedNamesKeepTheOriginalFileType() {
        assertEquals("report.pdf.huff", HuffmanCompressor.compressedName("report.pdf"));
        assertEquals("report.pdf", HuffmanCompressor.restoredName("report.pdf.huff"));
        assertEquals("restored_old.txt", HuffmanCompressor.restoredName("old.txt"));
    }
}
