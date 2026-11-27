package com.devtrack.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="projects")
public class Project {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String name;
 @Column(length=1200) public String description;
 public String status="ACTIVE";
 public LocalDateTime createdAt=LocalDateTime.now();
 public Project(){}
}
