package com.rewire.backend.exception;

/**
 * Lancada quando o usuario esta autenticado (token valido) mas nao tem o
 * nivel de acesso necessario para o conteudo pedido (ex: sem compra vitalicia,
 * sem assinatura ativa).
 */
public class ForbiddenContentException extends RuntimeException {

    public ForbiddenContentException(String message) {
        super(message);
    }
}
