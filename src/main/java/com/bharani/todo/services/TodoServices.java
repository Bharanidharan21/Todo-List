package com.bharani.todo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bharani.todo.entity.Todo;
import com.bharani.todo.repository.TodoRepository;
@Service
public class TodoServices {
	@Autowired							
	private TodoRepository todoRepository;
	public Todo createTodo(Todo todo) {
		return todoRepository.save(todo);	
	}
	public Todo getTodoById(long id) {
		return todoRepository.findById(id).orElseThrow(()->new RuntimeException("todo not found"));
	}
	public List<Todo> getTodos(){
		return todoRepository.findAll();
	}
	public Todo updateTodo(Todo todo) {
		return todoRepository.save(todo);
	}
	public void deleteTodoById(long id) {
		 todoRepository.delete(getTodoById(id));
	}
	public void deleteTodo(Todo todo) {
		todoRepository.delete(todo);
	}

}
