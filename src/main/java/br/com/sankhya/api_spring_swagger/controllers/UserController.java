package br.com.sankhya.api_spring_swagger.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sankhya.api_spring_swagger.dto.UserRequestDto;
import br.com.sankhya.api_spring_swagger.dto.UserResponseDto;
import br.com.sankhya.api_spring_swagger.model.User;
import br.com.sankhya.api_spring_swagger.repository.UserRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserRepository repository;

	@GetMapping()
	public List<User> getUsers() {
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
	public ResponseEntity<UserResponseDto> save(@Valid @RequestBody UserRequestDto userRequestDto) {
		User user = userRequestDto.toEntity();
		repository.save(user);
		return ResponseEntity.status(201).body(new UserResponseDto(user));
	}

	@PutMapping("/{codusu}")
	public ResponseEntity<Void> putUser(@PathVariable Integer codusu, @RequestBody UserRequestDto userRequestDto) {

		User user = userRequestDto.toEntity();

		user.setCodusu(codusu);

		repository.update(user);

		return ResponseEntity.ok().build();
	}
}
