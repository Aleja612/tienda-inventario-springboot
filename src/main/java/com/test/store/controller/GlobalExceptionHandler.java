package com.test.store.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.test.store.exception.BusinessLogicException;
import com.test.store.exception.ResourceNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Maneja 404 NOT FOUND para recursos inexistentes (e.g., producto o pedido no encontrado)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND); // 404
    }

    // Maneja 400 BAD REQUEST para errores de lógica de negocio (e.g., Stock insuficiente, Pedido ya recibido)
    @ExceptionHandler(BusinessLogicException.class)
    public ResponseEntity<String> handleBusinessLogic(BusinessLogicException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST); // 400
    }

    // Maneja 500 INTERNAL SERVER ERROR para cualquier otra excepción no controlada
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {
        // En producción, se debería loggear el stack trace completo.
        return new ResponseEntity<>("An internal server error occurred.", HttpStatus.INTERNAL_SERVER_ERROR); // 500
    }
}