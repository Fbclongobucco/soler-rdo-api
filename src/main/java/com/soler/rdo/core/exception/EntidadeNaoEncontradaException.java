package com.soler.rdo.core.exception;

public class EntidadeNaoEncontradaException extends DomainException {

    public EntidadeNaoEncontradaException(String entidade, Long id) {
        super("Entidade " + entidade + " com id " + id + " não encontrada");
    }

    public EntidadeNaoEncontradaException(String entidade, String identificador) {
        super("Entidade " + entidade + " '" + identificador + "' não encontrada");
    }
}
