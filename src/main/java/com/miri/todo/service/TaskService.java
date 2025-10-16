package com.miri.todo.service;

import com.miri.todo.model.Task;
import com.miri.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> findAll() {
        return repo.findAll();
    }

    public Task findByIdOrThrow(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
    }

    public Task create(Task t) {
        t.setId(null);
        return repo.save(t);
    }

    public Task update(Long id, Task incoming) {
        Task existing = findByIdOrThrow(id);
        existing.setTitle(incoming.getTitle());
        existing.setDescription(incoming.getDescription());
        existing.setDueDate(incoming.getDueDate());
        existing.setCompleted(incoming.isCompleted());
        return repo.save(existing);
    }

    public Task complete(Long id) {
        Task t = findByIdOrThrow(id);
        t.setCompleted(true);
        return repo.save(t);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}