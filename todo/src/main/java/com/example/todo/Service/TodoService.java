package com.example.todo.Service;

import java.util.List;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;

public interface TodoService {
    TodoModel postTodo(TodoRequest Request); //create a new todo item
    List<TodoModel> getAllTodo(); //retrieve all todo items
    TodoModel getTodoById(Long id); //retrieve a todo item by its id
    TodoModel updateTodo(Long id, TodoRequest Request); //update a todo item by its id
    void deleteTodo(Long id); //delete a todo item by its id   

}
