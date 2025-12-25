package com.todo_application.TodoApplication.repositories;

import com.todo_application.TodoApplication.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {

}
