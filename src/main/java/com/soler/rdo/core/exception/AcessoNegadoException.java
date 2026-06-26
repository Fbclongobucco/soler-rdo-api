package com.soler.rdo.core.exception;

public class AcessoNegadoException extends DomainException {

    public AcessoNegadoException(String message) {
        super(message);
    }

    public AcessoNegadoException() {
        super("Acesso negado");
    }
}
