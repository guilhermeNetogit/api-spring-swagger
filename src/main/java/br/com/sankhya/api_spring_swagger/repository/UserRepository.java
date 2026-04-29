package br.com.sankhya.api_spring_swagger.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import br.com.sankhya.api_spring_swagger.exceptions.BusinessException;
import br.com.sankhya.api_spring_swagger.exceptions.CamposObrigatoriosException;
import br.com.sankhya.api_spring_swagger.model.User;

@Repository
public class UserRepository {

	public void save(User usuario){
	
		if (usuario.getCodusu() != null) {
			throw new BusinessException("Para cadastrar um novo usuário, deixe o codusu vazio.");
		}
		validarCampos(usuario);
		System.out.println("INSERT - Codusu não foi informado. Criando um novo usuário...");
    }

    public void update(User usuario){
    	
    	if (usuario.getCodusu() == null) {
			throw new BusinessException("Para atualizar um cadastro, é necessário informar o cód. do usuário.");
		}
		this.finById(usuario.getCodusu());
		validarCampos(usuario);
        System.out.println("UPDATE - Aplicando alterações no usuário " + usuario.getCodusu());
    }
    
    private void validarCampos(User usuario) {
        if (usuario.getNomeusu() == null) throw new CamposObrigatoriosException("login");
        if (usuario.getSenha() == null) throw new CamposObrigatoriosException("senha");
    }
    
    public void remove(Integer codusu){
    	User user = finById(codusu);
        System.out.println(String.format("DELETE/codusu - Removendo usuário: %d %s.", codusu,user.getNomeusu()));
    }
    
    public List<User> listAll(){
        System.out.println("LIST - Listando usários do sistema");
        List<User> usuarios = new ArrayList<>();
        usuarios.add(new User(1,"gleyson","strongPassword", "90204210003", "999872040", LocalDate.parse("1975-03-23")));
        usuarios.add(new User(2,"frank","masterpass", "49942827064", "33363232", LocalDate.parse("1980-07-13")));
        usuarios.add(new User(3,"ana.silva", "p@ss123", "12345678901", "988776655", LocalDate.parse("1992-05-10")));
        usuarios.add(new User(4,"marcos.vinicius", "marcos88", "23456789012", "977665544", LocalDate.parse("1988-12-01")));
        usuarios.add(new User(5,"julia.oliveira", "juju_pass", "34567890123", "966554433", LocalDate.parse("1998-01-27")));
        usuarios.add(new User(6,"roberto.carlos", "robert99", "45678901234", "955443322", LocalDate.parse("1952-02-15")));
        usuarios.add(new User(7,"aline.resende", "aline#2023", "56789012345", "944332211", LocalDate.parse("1990-11-30")));
        usuarios.add(new User(8,"bruno.lima", "brunol01", "67890123456", "933221100", LocalDate.parse("1985-04-12")));
        usuarios.add(new User(9,"carla.souza", "carla!123", "78901234567", "922110099", LocalDate.parse("1998-06-25")));
        usuarios.add(new User(10,"diego.nogueira", "diego_dev", "89012345678", "911009988", LocalDate.parse("1983-09-05")));
        return usuarios;
    }
    
    public User finById(Integer codusu){
        System.out.println(String.format("FIND/codusu - Recebendo o codusu: %d para localizar um usuário", codusu));
        return listAll().stream()
        		.filter(user -> user.getCodusu().equals(codusu))
        		.findFirst()
        		.orElseThrow(() -> new BusinessException(String.format("Usuário cód. %d não localizado", codusu)));
    }
}
