import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

public class WordFileRepository {
    private final Path filePath;
    private final Random random;

    public WordFileRepository() {
        this("palabras.txt");
    }

    public WordFileRepository(String fileName) {
        this.filePath = Paths.get(fileName);
        this.random = new Random();
    }

    public String getRandomWord() throws IOException {
        if (!Files.exists(filePath) || !Files.isReadable(filePath)) {
            throw new IOException("No se encontró o no se puede leer el archivo: " + filePath);
        }

        List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);

        if (lines.isEmpty()) {
            throw new IOException("El archivo de palabras está vacío.");
        }

        int index = random.nextInt(lines.size());
        return lines.get(index).trim();
    }
}