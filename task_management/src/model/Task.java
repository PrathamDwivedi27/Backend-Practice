package model;

public class Task {
    private final String taskId;
    private TaskPriority taskPriority;
    private TaskStatus taskStatus;
    private User assignee;
    private String title ;
    private String description;

    public Task(String taskId, TaskPriority taskPriority, String title, String description){
        this.taskId=taskId;
        this.taskPriority=taskPriority;
        this.taskStatus=TaskStatus.OPEN;
        this.title=title;
        this.description=description;
        this.assignee=null;
    }

    // Getters
    public String getId() { return taskId; }
    public TaskStatus getStatus() { return taskStatus; }
    public User getAssignee() { return assignee; }
    public TaskPriority getPriority() { return taskPriority; }
    public String getTitle(){ return title; }
    public String getDescription() { return description; }

    // Setters for updatable fields
    public void setStatus(TaskStatus status) { this.taskStatus = status; }
    public void setAssignee(User assignee) { this.assignee = assignee; }
    public void setPriority(TaskPriority priority) { this.taskPriority = priority; }
}
