package sv.edu.ues.gestor_proyectos_api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sv.edu.ues.gestor_proyectos_api.dto.TareaRequestDTO;
import sv.edu.ues.gestor_proyectos_api.dto.TareaResponseDTO;
import sv.edu.ues.gestor_proyectos_api.entity.Proyecto;
import sv.edu.ues.gestor_proyectos_api.entity.Tarea;
import sv.edu.ues.gestor_proyectos_api.exception.ResourceNotFoundException;
import sv.edu.ues.gestor_proyectos_api.repository.ProyectoRepository;
import sv.edu.ues.gestor_proyectos_api.repository.TareaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TareaService {

    private final TareaRepository tareaRepository;
    private final ProyectoRepository proyectoRepository;

    public List<TareaResponseDTO> listar() {
        return tareaRepository.findAll().stream().map(this::aDTO).toList();
    }

    public List<TareaResponseDTO> listarPorProyecto(Long proyectoId) {
        buscarProyecto(proyectoId);
        return tareaRepository.findByProyectoId(proyectoId).stream().map(this::aDTO).toList();
    }

    public TareaResponseDTO obtenerPorId(Long id) {
        return aDTO(buscar(id));
    }

    public TareaResponseDTO crear(TareaRequestDTO dto) {
        Tarea tarea = new Tarea();
        copiarDatos(dto, tarea);
        return aDTO(tareaRepository.save(tarea));
    }

    public TareaResponseDTO actualizar(Long id, TareaRequestDTO dto) {
        Tarea tarea = buscar(id);
        copiarDatos(dto, tarea);
        return aDTO(tareaRepository.save(tarea));
    }

    public void eliminar(Long id) {
        tareaRepository.delete(buscar(id));
    }

    private Tarea buscar(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id " + id));
    }

    private Proyecto buscarProyecto(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado con id " + id));
    }

    private void copiarDatos(TareaRequestDTO dto, Tarea tarea) {
        tarea.setNombre(dto.getNombre());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setProyecto(buscarProyecto(dto.getProyectoId()));
    }

    private TareaResponseDTO aDTO(Tarea t) {
        return new TareaResponseDTO(t.getId(), t.getNombre(), t.getDescripcion(), t.getProyecto().getId());
    }
}