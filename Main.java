import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] arg){
        // 1. Khởi tạo tầng quản lý (Service)
        TaskManager manager = new TaskManager();
        TaskStorage storage = new FileTaskStorage();

        System.out.println("=== 1. THÊM DỮ LIỆU MẪU ===");
        try {
            // Thêm các công việc hợp lệ
            manager.addTask(new Task("T01", "Học Java Core", 1, TaskStatus.DONE));
            manager.addTask(new Task("T02", "Tìm hiểu Stream API", 3, TaskStatus.IN_PROGRESS));
            manager.addTask(new Task("T03", "Thiết kế Database", 5, TaskStatus.IN_PROGRESS));
            manager.addTask(new Task("T04", "Cài đặt Spring Boot", 2, TaskStatus.TODO));
            System.out.println("-> Đã thêm thành công 4 công việc mẫu!");

            // Cố tình thêm một công việc bị TRÙNG ID ("T01") để kiểm tra ngoại lệ
            System.out.println("\n-> Đang thử thêm task trùng ID 'T01'...");
            manager.addTask(new Task("T01", "Công việc bị trùng", 4, TaskStatus.TODO));

        } catch (IllegalArgumentException e) {
            // Bắt lỗi từ TaskManager ném ra và in thông báo an toàn, không làm sập chương trình
            System.out.println("[Bắt lỗi thành công] " + e.getMessage());
        }

        // System.out.println("\n=== 2. TÌM KIẾM THEO ID (DÙNG OPTIONAL) ===");
        // // Trường hợp tìm thấy ID
        // Optional<Task> foundTask = manager.findById("T02");
        // foundTask.ifPresentOrElse(
        //     task -> System.out.println("Tìm thấy T02: " + task),
        //     () -> System.out.println("Không tìm thấy công việc T02")
        // );

        // // Trường hợp không tìm thấy ID
        // Optional<Task> notFoundTask = manager.findById("T99");
        // notFoundTask.ifPresentOrElse(
        //     task -> System.out.println("Tìm thấy T99: " + task),
        //     () -> System.out.println("Không tìm thấy công việc có ID 'T99'")
        // );

        // System.out.println("\n=== 3. LỌC THEO TRẠNG THÁI (IN_PROGRESS) & SẮP XẾP PRIORITY GIẢM DẦN ===");
        // List<Task> inProgressTasks = manager.getTasksByStatus(TaskStatus.IN_PROGRESS);
        // for (Task t : inProgressTasks) {
        //     System.out.println(t);
        // }

        storage.saveToFile(manager.getAllTasks(), "tasks.txt");

        List<Task> loaded = storage.loadFromFile("tasks.txt");
        for(Task task : loaded){
            System.out.println(task);
        }

    }
}
