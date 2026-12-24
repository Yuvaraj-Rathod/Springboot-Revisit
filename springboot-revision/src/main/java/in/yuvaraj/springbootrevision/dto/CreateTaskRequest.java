package in.yuvaraj.springbootrevision.dto;


public class CreateTaskRequest {
       
    private String title;
    private String description;
    private String status = "PENDING";     //Default status state

    public CreateTaskRequest() {}  //No-argument constructor 

    // Getters and Setters
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
