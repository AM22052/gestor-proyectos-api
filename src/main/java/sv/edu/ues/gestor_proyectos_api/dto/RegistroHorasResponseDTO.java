package sv.edu.ues.gestor_proyectos_api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistroHorasResponseDTO {
    private Long id;
    private Long tareaId;
    private Long empleadoId;
    private Double horasTrabajadas;
    private LocalDate fecha;
}