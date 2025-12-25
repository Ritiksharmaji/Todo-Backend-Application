package com.todo_application.TodoApplication.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoResponse {

    private Long id;
    private String text;
    private String completed;

}
