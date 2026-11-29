package sv.edu.ues.gestor_proyectos_api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistroHorasRequestDTO {

    @NotNull(message = "La tarea es obligatoria")
    private Long tareaId;

    @NotNull(message = "El empleado es obligatorio")
    private Long empleadoId;

    @NotNull(message = "Las horas trabajadas son obligatorias")
    @Positive(message = "Las horas deben ser mayores que 0")
    @Max(value = 24, message = "Las horas no pueden pasar de 24")
    private Double horasTrabajadas;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;
}
