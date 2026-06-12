package com.platzi.play.domain.exception;

public class MovieIdAlreadyExistsException extends RuntimeException {
    public MovieIdAlreadyExistsException(long id){

        super("La pelicula con el id (" + id + ") no existe.");
    }

}
