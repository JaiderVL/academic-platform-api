package com.academic.platform.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotaDTO {

    private Long id;

    @NotNull(message = "El alumno es obligatorio")
    private Long alumnoId;

    private String alumnoNombre;

    @NotNull(message = "La materia es obligatoria")
    private Long materiaId;

    private String materiaNombre;

    @NotNull(message = "El valor de la nota es obligatorio")
    @DecimalMin(value = "0.0", message = "La nota mínima es 0.0")
    @DecimalMax(value = "5.0", message = "La nota máxima es 5.0")
    @Digits(integer = 1, fraction = 2, message = "La nota debe tener máximo 1 dígito entero y 2 decimales")
    private BigDecimal valor;

    @NotNull(message = "La fecha de registro es obligatoria")
    @PastOrPresent(message = "La fecha de registro no puede ser futura")
    private LocalDate fechaRegistro;

    private LocalDateTime createdAt;
}
