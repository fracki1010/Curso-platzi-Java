package com.platzi.play.web.exception;

import com.platzi.play.domain.exception.MovieAlreadyExistsException;
import com.platzi.play.domain.exception.MovieIdAlreadyExistsException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class RestExceptionHadler {

    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<Error> hadleException(MovieAlreadyExistsException ex){
        Error error = new Error("movie-already-exists", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MovieIdAlreadyExistsException.class)
    public ResponseEntity<Error> idException(MovieIdAlreadyExistsException ex){
        Error error = new Error("movie-id-already-exists", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<Error>> hadleException(MethodArgumentNotValidException ex){
        List<Error> errors = new ArrayList<>();

        //Validaciones erroneas
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            //El mensaje por defecto es el que yo estoy poniendo en los validadores
            errors.add(new Error(error.getField(), error.getDefaultMessage()));
        });

        return ResponseEntity.badRequest().body(errors);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> hadleException (Exception ex){
        Error error = new Error("unknown-error", ex.getMessage());
        ex.printStackTrace();
        return ResponseEntity.internalServerError().body(error);
    }

}
