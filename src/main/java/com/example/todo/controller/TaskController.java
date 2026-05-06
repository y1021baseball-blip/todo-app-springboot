package com.example.todo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.todo.entity.Task;
import com.example.todo.repository.TaskRepository;

@RestController
@RequestMapping("/tasks")
public class TaskController{
    private final TaskRepository repository;
    public TaskController(TaskRepository repository){
        this.repository = repository;
    }

    //一覧取得
    @GetMapping
    public List<Task> getAll(){
        return repository.findAll();
    }

    // 登録
    @PostMapping
    public Task create(@RequestBody Task task) {
        return repository.save(task);
    }

    // 削除
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    //更新
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
    task.setId(id);
    return repository.save(task);
    }

}