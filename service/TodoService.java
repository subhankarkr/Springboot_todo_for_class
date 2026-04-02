package com.example.demo.service;

import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private static final String TODO_SEQUENCE = "todo_sequence";

    private final TodoRepository todoRepository;
    private final SequenceGeneratorService sequenceGeneratorService;

    public TodoService(TodoRepository todoRepository, SequenceGeneratorService sequenceGeneratorService) {
        this.todoRepository = todoRepository;
        this.sequenceGeneratorService = sequenceGeneratorService;
    }

    public Todo createTodo(Todo todo) {
        todo.setId(sequenceGeneratorService.generateSequence(TODO_SEQUENCE));
        if (todo.getTitle() == null) {
            todo.setTitle("");
        }
        return todoRepository.save(todo);
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Todo getTodoById(Integer id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    public Todo updateTodo(Integer id, Todo todo) {
        Todo existingTodo = getTodoById(id);
        existingTodo.setTitle(todo.getTitle());
        existingTodo.setStatus(todo.isStatus());
        return todoRepository.save(existingTodo);
    }

    public void deleteTodo(Integer id) {
        Todo todo = getTodoById(id);
        todoRepository.delete(todo);
    }
}
