import model.Task;
import model.TaskPriority;
import model.TaskStatus;
import model.User;
import service.TaskService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        TaskService taskService = new TaskService();

        System.out.println("--- Creating Users ---");
        User user1 = taskService.createUser("Alice");
        User user2 = taskService.createUser("Bob");

        System.out.println("\n--- Creating Tasks ---");
        Task task1 = taskService.createTask("Setup Database", "Install Postgres", TaskPriority.HIGH);
        Task task2 = taskService.createTask("Create Login API", "Implement JWT auth", TaskPriority.MEDIUM);
        Task task3 = taskService.createTask("Fix UI Bug", "Header overlaps", TaskPriority.LOW);

        System.out.println("\n--- Assigning Tasks ---");
        taskService.assignTask(task1.getId(), user1.getUserId());
        taskService.assignTask(task2.getId(), user1.getUserId());
        taskService.assignTask(task3.getId(), user2.getUserId());

        System.out.println("\n--- Updating Status ---");
        taskService.updateTaskStatus(task1.getId(), TaskStatus.IN_PROGRESS);
        taskService.updateTaskStatus(task3.getId(), TaskStatus.RESOLVED);

        System.out.println("\n--- Querying Alice's Tasks ---");
        List<Task> alicesTasks = taskService.getTasksByUser(user1.getUserId());
        for (Task t : alicesTasks) {
            // Manually formatting the output instead of relying on toString()
            System.out.println("[" + t.getId() + "] " + t.getTitle() + " - Status: " + t.getStatus());
        }

        System.out.println("\n--- Querying Resolved Tasks ---");
        List<Task> resolvedTasks = taskService.getTasksByStatus(TaskStatus.RESOLVED);
        for (Task t : resolvedTasks) {
            System.out.println("[" + t.getId() + "] " + t.getTitle() + " - Status: " + t.getStatus());
        }
    }
}