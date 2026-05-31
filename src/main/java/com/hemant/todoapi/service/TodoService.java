package com.hemant.todoapi.service;

import com.hemant.todoapi.dao.TodoRepository;
import com.hemant.todoapi.dao.UserRepository;
import com.hemant.todoapi.dto.ResponseDto;
import com.hemant.todoapi.dto.TodoDto;
import com.hemant.todoapi.model.Todo;
import com.hemant.todoapi.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class TodoService {
    @Autowired
    UserRepository userRepository;

    @Autowired
    TodoRepository todoRepository;

    public ResponseDto createTodo(TodoDto todoDto) {
        Long userId = todoDto.getUserId();
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return ResponseDto.builder()
                    .success(false)
                    .message("No user exists with the given user ID")
                    .build();
        }

        Todo todo = new Todo();
        todo.setTask(todoDto.getTask());
        todo.setIsCompleted(todoDto.getIsCompleted());
        todo.setUser(user);

        Todo createTodo = todoRepository.save(todo);
        return ResponseDto.builder()
                .success(true)
                .message("Todo is create successfully.")
                .data(createTodo)
                .build();
    }
}
