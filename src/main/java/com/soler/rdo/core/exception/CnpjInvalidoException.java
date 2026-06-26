package com.soler.rdo.core.exception;

public class CnpjInvalidoException extends DadosInvalidosException {

    public CnpjInvalidoException(String cnpj) {
        super("CNPJ " + cnpj + " inválido");
    }
}
