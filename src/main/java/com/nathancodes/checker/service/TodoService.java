package com.nathancodes.checker.service;

import com.nathancodes.checker.model.Todo;
import org.springframework.stereotype.Service;
import com.nathancodes.checker.repository.TodoRepository;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public List<Todo> getAll() {
        return  repository.findAll();
    }

    public Todo getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    public Todo create(Todo todo) {
        return repository.save(todo);
    }

    public Todo update(Long id, Todo updatedTodo) {
        Todo existing = getById(id);
        existing.setTitle(updatedTodo.getTitle());
        existing.setDescription(updatedTodo.getDescription());
        existing.setCompleted(updatedTodo.isCompleted());

        return  repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
