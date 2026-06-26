package com.soler.rdo.core.exception;

public class EmailJaCadastradoException extends RegraNegocioException {

    public EmailJaCadastradoException(String email) {
        super("E-mail " + email + " já está em uso");
    }
}
