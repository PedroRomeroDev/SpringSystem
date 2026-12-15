package com.spring_system.first_springSystem.exception;

public class NaoEncontradoException extends RuntimeException{
    public NaoEncontradoException (String mensagem) {
        super(mensagem);
    }
}
