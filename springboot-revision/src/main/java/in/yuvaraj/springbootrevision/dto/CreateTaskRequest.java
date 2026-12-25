package in.yuvaraj.springbootrevision.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CreateTaskRequest {

    @NotBlank(message = "Title cannot be blank")
    @Size(max=100,message="Title cannot exceed 100 characters")
    private String title;

    @Size(max=500,message = "Description cannot exceed 500 characters")
    private String description;

    @NotNull(message = "Status cannot be null")
    @Pattern(
        regexp = "PENDING|IN_PROGRESS|COMPLETED",
        message = "Status must be PENDING, IN_PROGRESS or COMPLETED"
    )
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
