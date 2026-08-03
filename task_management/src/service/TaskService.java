package service;

import java.util.HashMap;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

import model.Task;
import model.TaskPriority;
import model.TaskStatus;
import model.User;


public class TaskService {
    HashMap<String, User> users;
    HashMap<String, Task> tasks;

    public TaskService(){
        this.users=new HashMap<>();
        this.tasks=new HashMap<>();
    }

    public User createUser(String name){
        String userId= UUID.randomUUID().toString().substring(0,5);
        User user=new User(userId, name);
        users.put(userId, user);
        return user;
    }

    public Task createTask(String title, String description, TaskPriority taskPriority){
        String taskId= UUID.randomUUID().toString().substring(0,5);
        Task task= new Task(taskId, taskPriority, title, description);
        tasks.put(taskId, task);
        System.out.println("Created: " + task.getId());
        return task;
    }

    public boolean assignTask(String taskId, String userId){
        if(!tasks.containsKey(taskId) || !users.containsKey(userId)){
            System.out.println("User or task not found");
            return false;
        }

        Task task= tasks.get(taskId);
        User user=users.get(userId);

        task.setAssignee(user);
        System.out.println("Assigned " + taskId + " to " + user.getUsername());

        return true;
    }

    public boolean updateTaskStatus(String taskId, TaskStatus newStatus) {
        if (!tasks.containsKey(taskId)) return false;
        
        Task task = tasks.get(taskId);
        task.setStatus(newStatus);
        System.out.println("Updated " + taskId + " status to " + newStatus);
        return true;
    }

    public List<Task> getTasksByUser(String userId) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.getAssignee() != null && task.getAssignee().getUserId().equals(userId)) {
                result.add(task);
            }
        }
        return result;
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }
        return result;
    }
}
