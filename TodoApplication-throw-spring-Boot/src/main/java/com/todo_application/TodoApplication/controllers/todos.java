package com.todo_application.TodoApplication.controllers;

import com.todo_application.TodoApplication.dtos.TodoRequest;
import com.todo_application.TodoApplication.dtos.TodoResponse;
import com.todo_application.TodoApplication.models.Todo;
import com.todo_application.TodoApplication.services.TodoServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class todos {

    private  final TodoServices todoServices;

    public todos(TodoServices todoServices) {
        this.todoServices = todoServices;
    }

    @PostMapping("/todo")
    public Todo createTodo(@RequestBody TodoRequest request) {
        return todoServices.createTodo(request);
    }

    @PutMapping("/todo/{id}")
    public Todo updateTodo(@RequestBody TodoRequest request, @PathVariable Long id){
        return todoServices.updateTodo(request, id);
    }

    @DeleteMapping("/todo/{id}")
    public String deleletTodo(@PathVariable Long id){
        return todoServices.deleteTodo(id);
    }

    // to get all the todos
    @GetMapping("/todos")
    public List<TodoResponse> getAllTodos(){
        return todoServices.getAllTodos();
    }

    // to get a todo
    @GetMapping("/todo/{id}")
    public TodoResponse getTodo(@PathVariable Long id){
        return todoServices.getTodo(id);
    }


}
