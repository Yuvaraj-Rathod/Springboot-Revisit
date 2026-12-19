package in.yuvaraj.springbootrevision.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tasks")
public class Task {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="title",nullable = false,length = 100)
    private String title;

    @Column(name = "description")     //TEXT type in db cannot match with string dttype
    private String  description;

    @Column(length = 20)
    private String status = "PENDING";

    protected Task() { }   //No arg constructor

}
