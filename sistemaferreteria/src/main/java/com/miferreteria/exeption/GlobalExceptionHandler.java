package com.miferreteria.exeption;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.miferreteria.exeption.RecursoNoEncontradoException;
import com.miferreteria.exeption.ValidacionException;

import com.miferreteria.dto.ErrorDTO;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> manejarErrorGeneral(Exception ex) {
        ErrorDTO error = new ErrorDTO("Ocurrió un error inesperado: " + ex.getMessage(), "ERROR_FATAL");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<ErrorDTO> manejarRecursoNoEncontrado(RecursoNoEncontradoException ex){
        ErrorDTO error = new ErrorDTO(ex.getMessage(), "RECURSO_NO_ENCONTRADO");
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ValidacionException.class)
    public ResponseEntity<ErrorDTO> manejaValidacionExcepcional(ValidacionException ex){
        ErrorDTO error = new ErrorDTO(ex.getMessage(), "ERROR_DE_VALIDACION");
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}

