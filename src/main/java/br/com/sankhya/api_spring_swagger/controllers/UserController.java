package br.com.sankhya.api_spring_swagger.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sankhya.api_spring_swagger.model.User;
import br.com.sankhya.api_spring_swagger.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserRepository repository;
	
	@GetMapping()
	public List<User>getUsers() {
		return repository.listAll();
	}
	
	@GetMapping("/{codusu}")
	public User getOne(@PathVariable("codusu") Integer codusu) {
		return repository.finById(codusu);
	}
	
	@DeleteMapping("/{codusu}")
	public void deleteUser(@PathVariable("codusu") Integer codusu) {
		repository.remove(codusu);
	}
	
	@PostMapping()
	public void postUser(@RequestBody User user) {
		repository.save(user);
	}
	
	@PutMapping()
	public void putUser(@RequestBody User user) {
		repository.update(user);
	}
}
