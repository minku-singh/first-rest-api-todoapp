package com.minku.todoAppRest;

import com.minku.todoAppRest.model.Task;
import com.minku.todoAppRest.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodoController {

    @Autowired
    private TaskService service;

    @GetMapping("tasks")
    public List<Task> findAllTasks(){
        return service.findAllTasks();
    }

    @GetMapping("tasks/{id}")
    public Task findTask(@PathVariable("id") int id){
        return service.findTaskById(id);
    }

    @PostMapping("tasks")
    public Task createTask(@RequestBody Task task){
        return service.createTask(task);
    }

    @PutMapping("tasks")
    public Task updateTask(@RequestBody Task task){
        return service.updateTask(task);
    }

    @DeleteMapping("tasks/{id}")
    public String deleteTask(@PathVariable("id") int id){
         service.deleteTask(id);
         return "deleted";
    }
}
