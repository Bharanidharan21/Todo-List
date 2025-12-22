package com.bharani.todo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bharani.todo.entity.Todo;
import com.bharani.todo.repository.TodoRepository;
import com.bharani.todo.services.TodoServices;

@RestController
@RequestMapping("/api/v1/todo")
public class TodoController {

    private final TodoRepository todoRepository; 
	@Autowired
	private TodoServices todoService;

    TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
	@GetMapping
	ResponseEntity<List<Todo>> getTodos(){
		return new ResponseEntity<List<Todo>>(todoService.getTodos(), HttpStatus.OK);
	}
	
	//Path variable
	@GetMapping("/{id}")
	ResponseEntity<Todo> getTodoById(@PathVariable long id) {
		try {
			Todo createdTodo =todoService.getTodoById(id);
			return new ResponseEntity<>(createdTodo,HttpStatus.CREATED);
			}catch(RuntimeException exception){
				return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
			}
	}

	@PostMapping("/create")
	ResponseEntity<Todo> createUser(@RequestBody Todo todo) {
		Todo createdTodo =todoService.createTodo(todo);
		return new ResponseEntity<>(createdTodo,HttpStatus.CREATED);
	}
	@PutMapping
	ResponseEntity<Todo> updateTodoById(@RequestBody Todo todo) {
		return new ResponseEntity<Todo>( todoService.updateTodo(todo),HttpStatus.OK);
	}
	@DeleteMapping("/{id}")
	void deleteTodoById(@PathVariable Long id){
		todoService.deleteTodoById(id);
	}

}
