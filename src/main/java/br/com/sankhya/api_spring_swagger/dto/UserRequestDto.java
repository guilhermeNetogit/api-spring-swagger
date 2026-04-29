package br.com.sankhya.api_spring_swagger.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

import org.hibernate.validator.constraints.br.CPF;

import br.com.sankhya.api_spring_swagger.model.User;

public record UserRequestDto(

		@NotBlank(message = "O campo nome não pode estar em branco")
		String nomeusu,
		@CPF(message = "O CNPJ/CPF deve ser válido.")
		String cnpj_cpf, 
		String telefone,
		String senha,
		LocalDate dtnsc) {
	
		public User toEntity() {
        return new User(
            null, // codusu é null porque o banco vai gerar
            this.nomeusu,
            this.senha,            
            this.cnpj_cpf,
            this.telefone,        
            this.dtnsc
        );
    }
}
