package com.example.todo.entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;  //タイトル
    private String description; //詳細
    private boolean completed; //完了フラグ
    private LocalDate deadline; //期限

    public Task() {
    }

    //getter / settere

    public Long getId(){
        return id;
    }

    public void setId(Long id) {
    this.id = id;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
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

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

}