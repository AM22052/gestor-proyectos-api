package sv.edu.ues.gestor_proyectos_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.edu.ues.gestor_proyectos_api.dto.EmpleadoRequestDTO;
import sv.edu.ues.gestor_proyectos_api.dto.EmpleadoResponseDTO;
import sv.edu.ues.gestor_proyectos_api.service.EmpleadoService;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @GetMapping
    public List<EmpleadoResponseDTO> listar() {
        return empleadoService.listar();
    }

    @GetMapping("/{id}")
    public EmpleadoResponseDTO obtener(@PathVariable Long id) {
        return empleadoService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO> crear(@Valid @RequestBody EmpleadoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(empleadoService.crear(dto));
    }

    @PutMapping("/{id}")
    public EmpleadoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody EmpleadoRequestDTO dto) {
        return empleadoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        empleadoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}