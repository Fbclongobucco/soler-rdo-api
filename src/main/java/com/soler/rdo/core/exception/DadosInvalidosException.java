package com.soler.rdo.core.exception;

public class DadosInvalidosException extends DomainException {

    public DadosInvalidosException(String message) {
        super(message);
    }

    public DadosInvalidosException(String campo, String motivo) {
        super("Campo " + campo + " inválido: " + motivo);
    }
}
