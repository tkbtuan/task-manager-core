import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();
    
    public void addTask(Task task){
        if(task == null){
            throw new IllegalArgumentException("Loi: doi tuong Task khong rong");
        }
        if(task.getTitle() == null){
            throw new IllegalArgumentException("Loi: Title khong de trong");
        }
        if (findById(task.getId()).isPresent()) {
            throw new IllegalArgumentException("Loi: ID " + task.getId() + " da ton tai!");
        }

        tasks.add(task);
    }

    public Optional<Task> findById(String id){
        if(id == null){
            return Optional.empty();
        }
        return tasks.stream()
                .filter(task -> id.equals(task.getId()))
                .findFirst(); 
    }

    public List<Task> getTasksByStatus(TaskStatus status){
        return tasks.stream()
                .filter(task -> task.getStatus() == status)
                .sorted(Comparator.comparingInt(Task::getPriority).reversed())
                .collect(Collectors.toList());

    }
}
