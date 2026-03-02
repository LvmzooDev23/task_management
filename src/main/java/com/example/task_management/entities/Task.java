package com.example.task_management.entities;

import com.example.task_management.enums.TypeTask;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Task extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    private TypeTask type;
    private boolean statut = true;
    @ManyToOne
    //@JoinColumn(name = "user_id")
    private User user;
    @OneToMany(mappedBy = "task")
    private List<Operation> operations;

}
