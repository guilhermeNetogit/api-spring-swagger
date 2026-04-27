package br.com.sankhya.api_spring_swagger.exceptions;

@SuppressWarnings("serial")
public class CamposObrigatoriosException extends BusinessException {

	public CamposObrigatoriosException(String campo) {
		super("O campo %s é obrigatório", campo);
	}

}
