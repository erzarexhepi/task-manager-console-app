package taskmanager;

import java.time.LocalDate;

/** One task: a title, a status, and a due date. */
public class Task {

    public enum Status { TODO, DONE }

    private final String title;
    private Status status;
    private final LocalDate dueDate;

    public Task(String title, LocalDate dueDate) {
        this(title, Status.TODO, dueDate);
    }

    public Task(String title, Status status, LocalDate dueDate) {
        this.title = title;
        this.status = status;
        this.dueDate = dueDate;
    }

    public String getTitle() {
        return title;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void complete() {
        status = Status.DONE;
    }

    @Override
    public String toString() {
        return "[" + status + "] " + title + " (due " + dueDate + ")";
    }
}
