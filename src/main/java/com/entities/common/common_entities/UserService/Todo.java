package com.entities.common.common_entities.UserService;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Todo {
        private String task;
        private LocalDate dueDate;
}
