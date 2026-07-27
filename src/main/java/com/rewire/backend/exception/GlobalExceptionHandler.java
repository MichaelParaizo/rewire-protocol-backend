package com.rewire.backend.exception;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Ponto unico de tratamento de erros da API, para nao repetir esse
 * "traducao de excecao para JSON" em cada controller.
 *
 * Todo handler aqui devolve a resposta via ResponseEntity (nunca deixando o
 * Spring cair no response.sendError() padrao dele) de proposito: sendError()
 * dispara um dispatch de erro que reprocessa a requisicao pela cadeia de
 * seguranca inteira de novo, e o JwtAuthenticationFilter e pulado nesse
 * segundo passe - isso faz qualquer erro (404, 400 de validacao, etc.)
 * virar um 401 enganoso. Ja caimos nessa duas vezes; por isso o cuidado.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ForbiddenContentException.class)
    public ResponseEntity<Map<String, String>> handleForbiddenContent(ForbiddenContentException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("error", e.getMessage()));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(ResourceNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Map<String, String>> handleAuthenticationException() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid email or password"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException e) {
        Map<String, String> errors = new LinkedHashMap<>();
        for (FieldError fieldError : e.getBindingResult().getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    // Corpo da requisicao ilegivel/nao conversivel (JSON invalido, ou um
    // campo com formato que o Jackson nao consegue converter - ex: uma data
    // "2026-07-20" sem hora enviada para um campo LocalDateTime). Sem esse
    // handler, o Spring caia no comportamento padrao dele (sendError), que
    // aciona o mesmo bug de error-dispatch de sempre e vira um 401 enganoso
    // em vez do 400 real. Foi exatamente isso que causava o "bug de admin
    // da Library": nao era autenticacao, era essa excecao sem tratamento.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleUnreadableBody() {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Malformed or unreadable request body"));
    }
}
