package sv.edu.ues.gestor_proyectos_api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HorasTotalesDTO {
    private Long id;
    private String nombre;
    private Double totalHoras;
}