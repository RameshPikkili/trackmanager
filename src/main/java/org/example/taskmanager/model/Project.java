package org.example.taskmanager.model;

import jakarta.persistence.*;
import org.example.taskmanager.enums.ProjectStatus;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status = ProjectStatus.ACTIVE;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;
}
