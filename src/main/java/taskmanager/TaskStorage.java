package taskmanager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves tasks to a text file and loads them back.
 * Each line has this format: STATUS;DUE_DATE;TITLE
 */
public class TaskStorage {

    private final Path file;

    public TaskStorage(Path file) {
        this.file = file;
    }

    public void save(List<Task> tasks) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Task task : tasks) {
            lines.add(task.getStatus() + ";" + task.getDueDate() + ";" + task.getTitle());
        }
        Files.write(file, lines);
    }

    public List<Task> load() throws IOException {
        List<Task> tasks = new ArrayList<>();
        if (!Files.exists(file)) {
            return tasks;
        }
        for (String line : Files.readAllLines(file)) {
            String[] parts = line.split(";", 3);
            if (parts.length == 3) {
                tasks.add(new Task(parts[2], Task.Status.valueOf(parts[0]), LocalDate.parse(parts[1])));
            }
        }
        return tasks;
    }
}
