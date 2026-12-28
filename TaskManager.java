import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class TaskManager {
    private final Map<String, Task> tasks = new HashMap<>();

    public List<Task> getAllTasks(){
        return new ArrayList<>(tasks.values());
    }

    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Loi: doi tuong Task khong rong");
        }
        if(task.getId() == null || task.getId().trim().isEmpty()){
            throw new IllegalArgumentException("Loi: ID khong de trong");            
        }
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Loi: Title khong de trong");
        }
        if (tasks.containsKey(task.getId())) {
            throw new IllegalArgumentException("Loi: ID " + task.getId() + " da ton tai!");
        }

        tasks.put(task.getId(), task);
    }

    public Optional<Task> findById(String id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(tasks.get(id));
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        return tasks.values().stream()
                .filter(task -> task.getStatus() == status)
                .sorted(Comparator.comparingInt(Task::getPriority).reversed())
                .collect(Collectors.toList());

    }

    public void updateTaskStatus(String id, TaskStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Loi: Trang thai moi khong duoc rong");
        }
        Task task = findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Loi: khong tim thay ID " + id));
        task.setStatus(newStatus);
    }

    public void deleteTask(String id){
        if (id == null || !tasks.containsKey(id)) {
            throw new IllegalArgumentException("loi: khong tim thayID "+ id +" de xoa" );
        }
        tasks.remove(id);
    }
}
