package com.example.todo.model;
import jakarta.persistence.GeneratedValue; //specifies the primary key generation strategy
import jakarta.persistence.GenerationType;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;


import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity   //jpa is used to map the class to a database table
@Table(name = "todo") //specifies the name of the table in the database
public class TodoModel {
    @Id  //specifies the primary key of the entity
    @GeneratedValue(strategy = GenerationType.IDENTITY) //specifies the primary key generation strategy
    
    private Long id; //specifies the primary key of the entity

    @Column(nullable = false)//column cannot be null
    private String title;

    @Column(columnDefinition = "TEXT") //specifies the column definition in the database
    private String description;

    @Column(nullable = false)   
    private boolean completed = false;

    @Column(nullable = false)
    private LocalDateTime createAt;

    @Column(nullable = false)
    private LocalDateTime updateAt;

    @PrePersist
    protected void createAt() {
       createAt = LocalDateTime.now();
       updateAt = createAt;
    }

    @PreUpdate
    protected void updateAt() {
        updateAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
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
    public boolean isCompleted() {
        return completed;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    public LocalDateTime getCreatedAt() {
        return createAt;
    }
    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }
    public LocalDateTime getUpdateAt() {
        return updateAt;
    }
    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }
    //this ffile is used to create the model for the todo application. It is used to map the data from the database to the application. It is also used to validate the data before saving it to the database.

}
