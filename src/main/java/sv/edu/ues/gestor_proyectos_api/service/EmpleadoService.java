package sv.edu.ues.gestor_proyectos_api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sv.edu.ues.gestor_proyectos_api.dto.EmpleadoRequestDTO;
import sv.edu.ues.gestor_proyectos_api.dto.EmpleadoResponseDTO;
import sv.edu.ues.gestor_proyectos_api.entity.Empleado;
import sv.edu.ues.gestor_proyectos_api.exception.ResourceNotFoundException;
import sv.edu.ues.gestor_proyectos_api.repository.EmpleadoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public List<EmpleadoResponseDTO> listar() {
        return empleadoRepository.findAll().stream().map(this::aDTO).toList();
    }

    public EmpleadoResponseDTO obtenerPorId(Long id) {
        return aDTO(buscar(id));
    }

    public EmpleadoResponseDTO crear(EmpleadoRequestDTO dto) {
        Empleado empleado = new Empleado();
        copiarDatos(dto, empleado);
        return aDTO(empleadoRepository.save(empleado));
    }

    public EmpleadoResponseDTO actualizar(Long id, EmpleadoRequestDTO dto) {
        Empleado empleado = buscar(id);
        copiarDatos(dto, empleado);
        return aDTO(empleadoRepository.save(empleado));
    }

    public void eliminar(Long id) {
        empleadoRepository.delete(buscar(id));
    }

    private Empleado buscar(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con id " + id));
    }

    private void copiarDatos(EmpleadoRequestDTO dto, Empleado empleado) {
        empleado.setNombre(dto.getNombre());
        empleado.setEmail(dto.getEmail());
        empleado.setCargo(dto.getCargo());
    }

    private EmpleadoResponseDTO aDTO(Empleado e) {
        return new EmpleadoResponseDTO(e.getId(), e.getNombre(), e.getEmail(), e.getCargo());
    }
}