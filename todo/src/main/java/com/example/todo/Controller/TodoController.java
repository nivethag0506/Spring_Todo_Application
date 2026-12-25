package com.example.todo.Controller;

import com.example.todo.TodoApplication;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.example.todo.Service.TodoService;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;

import jakarta.validation.Valid;

@RestController //post, get, put, delete
// htpp;//localhost:8080/api/todo/endpoint 
@RequestMapping("/api/todo") //base URL for all endpoints in this controller
public class TodoController {
    private final TodoApplication todoApplication;
    private final TodoService todoService;

    public TodoController(TodoService todoService, TodoApplication todoApplication) {
        this.todoService = todoService;
        this.todoApplication = todoApplication;
    }

    @PostMapping("/posttodo") // POST /api/todo
    public ResponseEntity<TodoModel> postTodo(@Valid @RequestBody TodoRequest Request) {
        TodoModel createdTodo = todoService.postTodo(Request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTodo);
    }

    @GetMapping("/getalltodo")
    public ResponseEntity<List<TodoModel>> getAllTodo() {
        return ResponseEntity.ok(todoService.getAllTodo());
    }
    @GetMapping("/gettodobyid/{id}")
    public ResponseEntity<TodoModel> getTodoById(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.getTodoById(id));

    }
    @PutMapping("/updatetodo/{id}")
    public ResponseEntity<TodoModel> updateTodo(@PathVariable Long id,  @RequestBody TodoRequest Request) {
        return ResponseEntity.ok(todoService.updateTodo(id, Request));
       
    }
    @DeleteExchange("/deletetodo/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page")
    public ResponseEntity<Page<TodoModel>> pagination(
            @PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(todoService.pagination(pageable));
    }
    


}
