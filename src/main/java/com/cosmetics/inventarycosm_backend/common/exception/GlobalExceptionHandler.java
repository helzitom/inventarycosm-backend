package com.cosmetics.inventarycosm_backend.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Manejador global de excepciones
 */
@RestControllerAdvice
public class GlobalExceptionHandler {


    /**
     * Excepción para cuando no se encuentre algún recurso
     */
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ProblemDetail handleNoEncontrado(RecursoNoEncontradoException ex) {
        return crearProblema(HttpStatus.NOT_FOUND, "Recurso no encontrado", ex.getMessage());
    }

    /**
     * Excepción para cuando hay algún problema de negocio
     */
    @ExceptionHandler({ConflictoNegocioException.class, StockInsuficienteException.class})
    public ProblemDetail handleConflicto(RuntimeException ex) {
        return crearProblema(HttpStatus.CONFLICT, "Conflicto de negocio", ex.getMessage());
    }

    /**
     * Excepción para argumentos inválidos
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleArgumentoInvalido(IllegalArgumentException ex){
        return crearProblema(HttpStatus.BAD_REQUEST , "Argumento invalido", ex.getMessage());
    }

    /***
     * Excepción que salta en caso de que se envíen datos que no cumplas las validaciones
     * Se crea un LinkedHashMap para guardar errores uno por uno (según el orden en el que llegaron)
     */

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidacion(MethodArgumentNotValidException ex){
        ProblemDetail problema = crearProblema(
                HttpStatus.BAD_REQUEST,
                "Error de validación",
                "La petición contiene campos inválidos"
        );

        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));

        problema.setProperty("errores", errores);
        return problema;
    }
    /**
     * Métood para darle el formato de: estado, titulo, detalle. Al problema (para el manejador de excepciones)
     */
    private ProblemDetail crearProblema(HttpStatus status, String titulo, String detalle){
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(status, detalle);
        problema.setTitle(titulo);
        return problema;
    }


}
