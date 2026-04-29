package br.com.sankhya.api_spring_swagger.model;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "codusu", "nomeusu", "senha", "cnpj_cpf", "telefone", "dtnsc" })

public class User {
	
	private Integer codusu;
	private String nomeusu;
	private String senha;
	private String cnpj_cpf;
	private String telefone;
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate dtnsc;
	
	public User() {}
	
	public User(Integer codusu, String nomeusu, String senha, String cnpj_cpf, String telefone, LocalDate dtnasc) {
		this.codusu = codusu;
		this.nomeusu = nomeusu;
		this.senha = senha;
		this.cnpj_cpf = cnpj_cpf;
		this.telefone = telefone;
		this.dtnsc = dtnasc;
	}
	
	public Integer getCodusu() {
		return codusu;
	}
	public void setCodusu(Integer codusu) {
		this.codusu = codusu;
	}
	public String getNomeusu() {
		return nomeusu;
	}
	public void setNomeusu(String nomeusu) {
		this.nomeusu = nomeusu;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getCnpj_cpf() {
		return cnpj_cpf;
	}
	public void setCnpj_cpf(String cnpj_cpf) {
		this.cnpj_cpf = cnpj_cpf;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public LocalDate getDtnsc() {
		return dtnsc;
	}
	public void setDtnsc(LocalDate dtnsc) {
		this.dtnsc = dtnsc;
	}
	
	@Override
	public String toString() {
		return "Usuario \n{"
				+ "codusu='" + codusu + '\''
				+ ", login='" + nomeusu + '\''
				+ ", password=" + senha + '\''
				+ ", cnpj/cpf=" + cnpj_cpf + '\''
				+ ", telefone=" + telefone +'\''
				+ ", nascimento=" + dtnsc + '\''
				+ '}';
	}
	
}
