package sv.edu.ues.gestor_proyectos_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.edu.ues.gestor_proyectos_api.dto.TareaRequestDTO;
import sv.edu.ues.gestor_proyectos_api.dto.TareaResponseDTO;
import sv.edu.ues.gestor_proyectos_api.service.TareaService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TareaController {

    private final TareaService tareaService;

    @GetMapping("/tareas")
    public List<TareaResponseDTO> listar() {
        return tareaService.listar();
    }

    @GetMapping("/tareas/{id}")
    public TareaResponseDTO obtener(@PathVariable Long id) {
        return tareaService.obtenerPorId(id);
    }

    @GetMapping("/proyectos/{proyectoId}/tareas")
    public List<TareaResponseDTO> listarPorProyecto(@PathVariable Long proyectoId) {
        return tareaService.listarPorProyecto(proyectoId);
    }

    @PostMapping("/tareas")
    public ResponseEntity<TareaResponseDTO> crear(@Valid @RequestBody TareaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tareaService.crear(dto));
    }

    @PutMapping("/tareas/{id}")
    public TareaResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody TareaRequestDTO dto) {
        return tareaService.actualizar(id, dto);
    }

    @DeleteMapping("/tareas/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tareaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
