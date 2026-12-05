public class Task {
    private String id;
    private String title;
    private int priority;
    private TaskStatus status;

    

    public Task(String id, String title, int priority, TaskStatus status) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.status = status;

    }

    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public int getPriority() {
        return priority;
    }
    public TaskStatus getStatus() {
        return status;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setPriority(int priority) {
        this.priority = priority;
    }
    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task [id=" + id + ", title=" + title + ", priority=" + priority + ", status=" + status + "]";
    }

    
}
