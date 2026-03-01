package com.devsu.hackerearth.backend.account.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
	 * Método que captura errores 404 y arma response para API
	 * 
	 * @param ex {@link ResourceNotFoundException} error capturado
	 * @return {@link ResponseEntity} con {@link ExceptionResponse} que contiene error maquetado
	 * 
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleNotFound(ResourceNotFoundException ex) {

        log.warn("Error al buscar el recurso: {}", ex);

        ExceptionResponse res = new ExceptionResponse();
        res.setCode(HttpStatus.NOT_FOUND.value());
        res.setMessage(ex.getMessage());
        res.setDate(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);
    }

    /**
	 * Método que captura errores por validación en dto y argumentos no válidos y arma response para API
	 * 
	 * @param ex {@link MethodArgumentNotValidException} error capturado
	 * @return {@link ResponseEntity} con {@link ExceptionResponse} que contiene error maquetado
	 * 
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {

        log.warn("Error de argumentos: {}", ex);

        Map<String, String> errors = new HashMap<>();
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            errors.put(fe.getField(), fe.getDefaultMessage());
        }

        ExceptionResponse res = new ExceptionResponse();
        res.setCode(HttpStatus.BAD_REQUEST.value());
        res.setMessage(errors.toString());
        res.setDate(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
    }

    /**
	 * Método que captura errores por argumentos y arma response para API
	 * 
	 * @param ex {@link IllegalArgumentException} error capturado
	 * @return {@link ResponseEntity} con {@link ExceptionResponse} que contiene error maquetado
	 * 
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExceptionResponse> handleIllegalArgumentException(IllegalArgumentException ex) {

        log.warn("Error por data inválida: {}", ex);

        ExceptionResponse res = new ExceptionResponse();
        res.setCode(HttpStatus.BAD_REQUEST.value());
        res.setMessage(ex.getMessage());
        res.setDate(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
    }
}
