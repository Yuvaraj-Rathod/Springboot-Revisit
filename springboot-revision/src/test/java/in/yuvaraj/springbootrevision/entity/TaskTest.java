package in.yuvaraj.springbootrevision.entity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    void shouldReturnTaskStringRepresentation() {

    Task task = new Task(
            "Learn Java",
            "Learn Core Java",
            "PENDING"
    );

    String result = task.toString();

    assertTrue(result.contains("Learn Java"));
    assertTrue(result.contains("Learn Core Java"));
    assertTrue(result.contains("PENDING"));
    }
}
