package taskmanager;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class TaskTest {

    @Test
    void newTaskStartsAsTodo() {
        Task task = new Task("Learn Java", LocalDate.of(2026, 12, 31));
        assertEquals(Task.Status.TODO, task.getStatus());
    }

    @Test
    void completeChangesStatusToDone() {
        Task task = new Task("Learn Java", LocalDate.of(2026, 12, 31));
        task.complete();
        assertEquals(Task.Status.DONE, task.getStatus());
    }

    @Test
    void savedTasksLoadBackTheSame(@TempDir Path folder) throws IOException {
        TaskStorage storage = new TaskStorage(folder.resolve("tasks.txt"));
        Task task = new Task("Write README", LocalDate.of(2026, 12, 20));
        task.complete();

        storage.save(List.of(task));
        List<Task> loaded = storage.load();

        assertEquals(1, loaded.size());
        assertEquals("Write README", loaded.get(0).getTitle());
        assertEquals(Task.Status.DONE, loaded.get(0).getStatus());
        assertEquals(LocalDate.of(2026, 12, 20), loaded.get(0).getDueDate());
    }
}
