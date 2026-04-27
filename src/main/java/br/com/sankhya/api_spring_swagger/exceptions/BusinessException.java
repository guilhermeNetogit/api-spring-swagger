package br.com.sankhya.api_spring_swagger.exceptions;

@SuppressWarnings("serial")
public class BusinessException extends RuntimeException {

    public BusinessException(String mensagem, Object ... params) {
        super(String.format(mensagem, params));
    }
}
