package com.minku.todoAppRest.service;

import com.minku.todoAppRest.model.Task;
import com.minku.todoAppRest.repo.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
public class TaskService {

    @Autowired
    private TaskRepository repo;
    public List<Task> findAllTasks() {
        return repo.findAll();
    }

    public Task createTask(Task task) {
        return repo.save(task);
    }

    public void deleteTask(int id) {
        repo.deleteById(id);
    }

    public Task findTaskById(int id) {
        return repo.findById(id).orElse(new Task());
    }

    public Task updateTask(Task task) {
        return repo.save(task);
    }
}
