package br.com.sankhya.api_spring_swagger.dto;

import java.time.LocalDate;

import br.com.sankhya.api_spring_swagger.model.User;

public record UserResponseDto(
	Integer codusu,
	String nomeusu,
    String senha,
    String cnpj_cpf,
    String telefone,
    LocalDate dtnsc) {
	
	public UserResponseDto(User user) {
        this(
            user.getCodusu(), 
            user.getNomeusu(),
            user.getSenha(),
            user.getCnpj_cpf(), 
            user.getTelefone(), 
            user.getDtnsc()
        );
    }
}
