package com.taller.tallerreparaciones.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> manejarRecursoNoEncontrado(ResourceNotFoundException ex) {


        return crearExcepcion(ex,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EstadoInvalidoException.class)
    public ResponseEntity<Object> manejarEstadoInvalido(EstadoInvalidoException ex) {

        return crearExcepcion(ex,HttpStatus.CONFLICT);

    }


    private ResponseEntity<Object>crearExcepcion(RuntimeException ex, HttpStatus status){
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("timestamp", LocalDateTime.now());
        cuerpo.put("message", ex.getMessage());
        cuerpo.put("status", status.value());

        return new ResponseEntity<>(cuerpo, status);

    }

}