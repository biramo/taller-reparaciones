package com.taller.tallerreparaciones.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> manejarRecursoNoEncontrado(ResourceNotFoundException ex) {


        return crearExcepcion(ex,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EstadoInvalidoException.class)
    public ResponseEntity<Object> manejarEstadoInvalido(EstadoInvalidoException ex) {

        return crearExcepcion(ex,HttpStatus.CONFLICT);

    }
    @ExceptionHandler(StockInsuficienteException.class)
       public ResponseEntity<Object> manejarStockInsuficiente(StockInsuficienteException ex) {

        return crearExcepcion(ex, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> manejarErroresDeValidacion(MethodArgumentNotValidException ex) {
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("timestamp", LocalDateTime.now());
        cuerpo.put("status", HttpStatus.BAD_REQUEST.value());
        cuerpo.put("message", "Error de validación en los campos enviados");

        // Extraemos los campos específicos que fallaron y sus mensajes
        Map<String, String> erroresCampos = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            erroresCampos.put(error.getField(), error.getDefaultMessage());
        }

        // Lo añadimos al cuerpo final para que el frontend sepa exactamente qué falló
        cuerpo.put("errors", erroresCampos);

        return new ResponseEntity<>(cuerpo, HttpStatus.BAD_REQUEST);
    }
    @org.springframework.web.bind.annotation.ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    public org.springframework.http.ResponseEntity<Object> manejarErrorDeLecturaJSON(org.springframework.http.converter.HttpMessageNotReadableException ex) {
        java.util.Map<String, Object> cuerpo = new java.util.HashMap<>();
        cuerpo.put("timestamp", java.time.LocalDateTime.now());
        cuerpo.put("status", org.springframework.http.HttpStatus.BAD_REQUEST.value());
        cuerpo.put("message", "Error de formato: Has enviado un texto en un campo numérico o un valor de Enum inválido");

        return new org.springframework.http.ResponseEntity<>(cuerpo, org.springframework.http.HttpStatus.BAD_REQUEST);
    }

    private ResponseEntity<Object>crearExcepcion(RuntimeException ex, HttpStatus status){
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("timestamp", LocalDateTime.now());
        cuerpo.put("message", ex.getMessage());
        cuerpo.put("status", status.value());

        return new ResponseEntity<>(cuerpo, status);

    }

}