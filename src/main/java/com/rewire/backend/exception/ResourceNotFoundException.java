package com.rewire.backend.exception;

/**
 * Recurso pedido (por id) nao existe.
 *
 * De proposito NAO usamos org.springframework.web.server.ResponseStatusException
 * aqui: ela dispara response.sendError(), que faz o servlet container
 * reprocessar a requisicao (dispatch de erro) por toda a cadeia de filtros de
 * novo - e o JwtAuthenticationFilter, sendo um OncePerRequestFilter, e
 * pulado nesse segundo passe, perdendo a autenticacao e virando um 401
 * enganoso no lugar do 404 real. Uma excecao propria tratada via
 * @ExceptionHandler evita esse problema.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
