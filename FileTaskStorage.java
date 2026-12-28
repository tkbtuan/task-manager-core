import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileTaskStorage implements TaskStorage{
    @Override
    public void saveToFile(List<Task> tasks, String filePath){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
            for(Task task : tasks){
                String line = task.getId() + "|" + task.getTitle() + "|" + task.getPriority() + "|" + task.getStatus();
                writer.write(line);
                writer.newLine();
            }
        } catch(IOException e){
            System.err.println("Loi ghi file: " + e.getMessage());
        }
    }

    @Override
    public List<Task> loadFromFile(String filePath){
        List<Task> loadedTasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if(parts.length == 4){
                    String id = parts[0];
                    String title = parts[1];
                    int priority = Integer.parseInt(parts[2]);
                    TaskStatus status = TaskStatus.valueOf(parts[3]); 

                    Task task = new Task(id, title, priority, status);
                    loadedTasks.add(task);
                }
            }
        } catch (Exception e) {
            System.err.println("Loi doc file: " + e.getMessage());
        }
        return loadedTasks;
    }
}
