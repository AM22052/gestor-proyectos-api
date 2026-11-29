package sv.edu.ues.gestor_proyectos_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.edu.ues.gestor_proyectos_api.dto.HorasTotalesDTO;
import sv.edu.ues.gestor_proyectos_api.dto.RegistroHorasRequestDTO;
import sv.edu.ues.gestor_proyectos_api.dto.RegistroHorasResponseDTO;
import sv.edu.ues.gestor_proyectos_api.service.RegistroHorasService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RegistroHorasController {

    private final RegistroHorasService registroHorasService;

    @GetMapping("/registros-horas")
    public List<RegistroHorasResponseDTO> listar() {
        return registroHorasService.listar();
    }

    @GetMapping("/registros-horas/{id}")
    public RegistroHorasResponseDTO obtener(@PathVariable Long id) {
        return registroHorasService.obtenerPorId(id);
    }

    @PostMapping("/registros-horas")
    public ResponseEntity<RegistroHorasResponseDTO> crear(@Valid @RequestBody RegistroHorasRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(registroHorasService.crear(dto));
    }

    @PutMapping("/registros-horas/{id}")
    public RegistroHorasResponseDTO actualizar(@PathVariable Long id,
                                               @Valid @RequestBody RegistroHorasRequestDTO dto) {
        return registroHorasService.actualizar(id, dto);
    }

    @DeleteMapping("/registros-horas/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        registroHorasService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tareas/{tareaId}/horas-totales")
    public HorasTotalesDTO totalPorTarea(@PathVariable Long tareaId) {
        return registroHorasService.totalPorTarea(tareaId);
    }

    @GetMapping("/proyectos/{proyectoId}/horas-totales")
    public HorasTotalesDTO totalPorProyecto(@PathVariable Long proyectoId) {
        return registroHorasService.totalPorProyecto(proyectoId);
    }
}
