package com.hemant.todoapi.controler;

import com.hemant.todoapi.dto.ResponseDto;
import com.hemant.todoapi.dto.TodoDto;
import com.hemant.todoapi.model.Todo;
import com.hemant.todoapi.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/todo")
public class TodoController {
    @Autowired
    TodoService todoService;

    @PostMapping
    public ResponseDto createTodo(@RequestBody TodoDto todoDto) {
        return todoService.createTodo(todoDto);
    }
}
