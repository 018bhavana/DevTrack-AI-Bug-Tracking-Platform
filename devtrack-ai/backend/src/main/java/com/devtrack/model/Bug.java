package com.devtrack.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="bugs")
public class Bug {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String title;
 @Column(nullable=false,length=5000) public String description;
 public String severity="MEDIUM";
 public String status="OPEN";
 public String reporter;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="project_id") public Project project;
 public LocalDateTime createdAt=LocalDateTime.now();
 public Bug(){}
}
