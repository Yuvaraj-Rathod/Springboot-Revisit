package in.yuvaraj.springbootrevision.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UpdateTaskRequest {

    @NotBlank(message = "Title cannot be blank")
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @NotNull(message = "Status cannot be null")
    @Pattern(
        regexp = "PENDING|IN_PROGRESS|COMPLETED",
        message = "Invalid task status"
    )
    private String status;

    public UpdateTaskRequest() {}

    // Constructors, getters and setters
    public UpdateTaskRequest(String title, String description, String status) {
    this.title = title;
    this.description = description;
    this.status = status;
}

// Getters and Setters

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}
}
