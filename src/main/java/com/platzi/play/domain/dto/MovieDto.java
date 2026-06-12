package com.platzi.play.domain.dto;

import com.platzi.play.domain.Genre;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MovieDto(
        Long id,

        @NotBlank(message = "El titulo es obligatorio")
        String title,

        @NotNull(message = "La duracion es obligatoria")
        @Positive(message = "La duracion debe ser un numero positivo")
        Integer duration,

        @NotNull(message = "El genero es obligatorio")
        Genre genre,

        @NotNull(message = "La fecha de lanzamiento es obligatoria")
        @PastOrPresent(message = "La fecha de lanzamiento no puede ser futura")
        LocalDate releaseDate,

        @NotNull(message = "El rating es obligatorio")
        @DecimalMin(value = "0.0", message = "El rating no puede ser menor que 0")
        @DecimalMax(value = "5.0", message = "El rating no puede ser mayor que 5")
        Double rating,

        @NotNull(message = "El estado es obligatorio")
        Boolean status
) {
}
