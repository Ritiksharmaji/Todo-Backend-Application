package com.todo_application.TodoApplication.services;

import com.todo_application.TodoApplication.dtos.TodoRequest;
import com.todo_application.TodoApplication.dtos.TodoResponse;
import com.todo_application.TodoApplication.models.Todo;
import com.todo_application.TodoApplication.repositories.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TodoServices {

    // now i have to write the services for todo app

    private final TodoRepository todoRepository;

    public TodoServices(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }


    public Todo createTodo(TodoRequest todoRequest){
        Todo todo = new Todo();
        todo.setText(todoRequest.getText());
        if(todoRequest.getCompleted() != null){
            todo.setCompleted(todoRequest.getCompleted());
        }else{
            todo.setCompleted("No");
        }
        return todoRepository.save(todo);
    }

    // update todo
    public Todo updateTodo(TodoRequest todoRequest, Long requestId){
        // find the todo based on give id
        // Fetch existing todo
        Todo todo = todoRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + requestId));

       if(todoRequest.getText() != null){
           todo.setText(todoRequest.getText());
       }
       if(todoRequest.getCompleted() != null){
           todo.setCompleted(todoRequest.getCompleted());
       }
        return todoRepository.save(todo);
    }

    // delete a  todo
    public String deleteTodo(Long requestId){
        // Fetch existing todo
        Todo todo = todoRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + requestId));

        todoRepository.delete(todo);
        return "Todo Removed successfully";
    }

    public List<TodoResponse> getAllTodos() {
        List<Todo> todos = todoRepository.findAll();
        List<TodoResponse> response = new ArrayList<>();

        for (Todo todo : todos) {
            TodoResponse todoResponse = new TodoResponse();
            todoResponse.setId(todo.getId());
            todoResponse.setText(todo.getText());
            todoResponse.setCompleted(todo.getCompleted());
            response.add(todoResponse);
        }
        return response;
    }
    public TodoResponse getTodo( Long requestId){
        // Fetch existing todo
        Todo todo = todoRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + requestId));
        TodoResponse todoResponse = new TodoResponse();
        todoResponse.setText(todo.getText());
        todoResponse.setCompleted(todo.getCompleted());
        todoResponse.setId(todo.getId());
        return todoResponse;
    }

}
