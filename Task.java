import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Task {
    static int idCount = 1;
    int id;
    String description;
    String status;
    String createdAt;
    String updatedAt;

    public Task(String description, String status) {
        this.id = Task.idCount;
        this.description = description;
        this.status = status;
        this.createdAt = LocalTime.now().truncatedTo(ChronoUnit.SECONDS).format(DateTimeFormatter.ISO_TIME);
        this.updatedAt = LocalTime.now().truncatedTo(ChronoUnit.SECONDS).format(DateTimeFormatter.ISO_TIME);
        Task.idCount += 1;
    }

    @Override
    public String toString() {
        return "Task " + this.id + ": " + this.description + ", Status: " + this.status + ", createdAt: " + this.createdAt + ", lastUpdatedAt: " + this.updatedAt;
    }
}
