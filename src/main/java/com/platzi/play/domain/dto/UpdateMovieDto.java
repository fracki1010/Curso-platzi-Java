package com.platzi.play.domain.dto;


import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record UpdateMovieDto(

        @NotBlank(message = "El titulo es obligatorio")
        String title,

        @PastOrPresent(message = "La fecha de lanzamiento no puede ser futura")
        LocalDate releaseDate,

        @DecimalMin(value = "0.0", message = "El rating no puede ser menor que 0")
        @DecimalMax(value = "5.0", message = "El rating no puede ser mayor que 5")
        Double rating,


        Boolean status
) {
}
