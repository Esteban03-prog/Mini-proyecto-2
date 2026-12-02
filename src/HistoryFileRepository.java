import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class HistoryFileRepository {
    private final Path filePath;

    public HistoryFileRepository() {
        this("historial.txt");
    }

    public HistoryFileRepository(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public void saveRecord(String playerName, String secretWord, String result, int errors) throws IOException {
        String line = playerName + ", " + secretWord + ", " + result + ", " + errors + System.lineSeparator();
        Files.writeString(
            filePath,
            line,
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );
    }

    public List<String> findAllRaw() throws IOException {
        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }
        return Files.readAllLines(filePath, StandardCharsets.UTF_8);
    }
}