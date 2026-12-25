package com.example.todo.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoServiceImpl implements TodoService {
    // Implement the methods defined in the TodoService interface
    
    private final TodoRepository todoRepository; 

    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository; // Constructor injection of the TodoRepository dependency
    }
        // This allows the service to interact with the database through the repository
        // The TodoRepository is responsible for performing CRUD operations on the TodoModel entity
        //constructor injection performs dependency injection, allowing the service to use the repository without creating a new instance
    @Override
    public TodoModel postTodo(TodoRequest Request) {
        // Create a new TodoModel instance from the TodoRequest DTO
        TodoModel todo = new TodoModel();
        todo.setTitle(Request.title());
        todo.setDescription(Request.description());
        todo.setCompleted(Request.completed() != null ? Request.completed() : false); // Set completed to false if null
        return todoRepository.save(todo);
    }

    @Override
    public List<TodoModel> getAllTodo() {
        return todoRepository.findAll(); // Retrieve all todo items from the database and return as list
    }

    @Override
    public TodoModel getTodoById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found with id: " + id));
                 // Retrieve a todo item by its id or throw an exception if not found
                 //lambda expression is used to create a custom exception message with the provided id
    }

    @Override
    public TodoModel updateTodo(Long id, TodoRequest Request) {
        TodoModel existingTodo = getTodoById(id); // Retrieve the existing todo item by its id
        existingTodo.setTitle(Request.title());
        existingTodo.setDescription(Request.description());
        existingTodo.setCompleted(Request.completed() != null ? Request.completed() : existingTodo.isCompleted()); // Update completed status if provided
        return todoRepository.save(existingTodo); // Save the updated todo item to the database
    }
    @Override
    public void deleteTodo(Long id) {
        TodoModel existingTodo = getTodoById(id); // Retrieve the existing todo item by its id
        todoRepository.delete(existingTodo); // Delete the todo item from the database
    }
    public Page<TodoModel> pagination(Pageable pageable) {
        return todoRepository.findAll(pageable); // Retrieve a paginated list of todo items from the database
    }
                
        
    

   

}
