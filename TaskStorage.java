import java.util.List;

public interface TaskStorage {
    void saveToFile(List<Task> tasks, String filePath);
    List<Task> loadFromFile(String filePath);
} 
