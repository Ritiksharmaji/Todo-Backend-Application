package com.todo_application.TodoApplication.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Setter
public class Todo extends BaseClass {

    private String text;
    private String completed;

    public Todo() {
    }

    public Todo(String completed, String text) {
        this.completed = completed;
        this.text = text;
    }
}
