public class Task {
    private int priority;
    private String deadline;
    private String description;
    private String name;
    private int id;
    private boolean status;

    public Task(int priority, String deadline, String description, String name, int id, boolean status){
        this.priority = priority;
        this.deadline = deadline;
        this.description = description;
        this.name = name;
        this.id = id;
        this.status = status;
    }

    public int getPriority() {
        return priority;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public int getId(){
        return id;
    }

    public boolean getStatus() {
        return status;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
