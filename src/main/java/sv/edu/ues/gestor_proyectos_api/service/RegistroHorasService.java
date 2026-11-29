package sv.edu.ues.gestor_proyectos_api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sv.edu.ues.gestor_proyectos_api.dto.HorasTotalesDTO;
import sv.edu.ues.gestor_proyectos_api.dto.RegistroHorasRequestDTO;
import sv.edu.ues.gestor_proyectos_api.dto.RegistroHorasResponseDTO;
import sv.edu.ues.gestor_proyectos_api.entity.Empleado;
import sv.edu.ues.gestor_proyectos_api.entity.Proyecto;
import sv.edu.ues.gestor_proyectos_api.entity.RegistroHoras;
import sv.edu.ues.gestor_proyectos_api.entity.Tarea;
import sv.edu.ues.gestor_proyectos_api.exception.ResourceNotFoundException;
import sv.edu.ues.gestor_proyectos_api.repository.EmpleadoRepository;
import sv.edu.ues.gestor_proyectos_api.repository.ProyectoRepository;
import sv.edu.ues.gestor_proyectos_api.repository.RegistroHorasRepository;
import sv.edu.ues.gestor_proyectos_api.repository.TareaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistroHorasService {

    private final RegistroHorasRepository registroHorasRepository;
    private final TareaRepository tareaRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;

    public List<RegistroHorasResponseDTO> listar() {
        return registroHorasRepository.findAll().stream().map(this::aDTO).toList();
    }

    public RegistroHorasResponseDTO obtenerPorId(Long id) {
        return aDTO(buscar(id));
    }

    public RegistroHorasResponseDTO crear(RegistroHorasRequestDTO dto) {
        RegistroHoras registro = new RegistroHoras();
        copiarDatos(dto, registro);
        return aDTO(registroHorasRepository.save(registro));
    }

    public RegistroHorasResponseDTO actualizar(Long id, RegistroHorasRequestDTO dto) {
        RegistroHoras registro = buscar(id);
        copiarDatos(dto, registro);
        return aDTO(registroHorasRepository.save(registro));
    }

    public void eliminar(Long id) {
        registroHorasRepository.delete(buscar(id));
    }

    public HorasTotalesDTO totalPorTarea(Long tareaId) {
        Tarea tarea = buscarTarea(tareaId);
        Double total = registroHorasRepository.totalHorasPorTarea(tareaId);
        return new HorasTotalesDTO(tarea.getId(), tarea.getNombre(), total == null ? 0.0 : total);
    }

    public HorasTotalesDTO totalPorProyecto(Long proyectoId) {
        Proyecto proyecto = proyectoRepository.findById(proyectoId)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado con id " + proyectoId));
        Double total = registroHorasRepository.totalHorasPorProyecto(proyectoId);
        return new HorasTotalesDTO(proyecto.getId(), proyecto.getNombre(), total == null ? 0.0 : total);
    }

    private RegistroHoras buscar(Long id) {
        return registroHorasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro de horas no encontrado con id " + id));
    }

    private Tarea buscarTarea(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id " + id));
    }

    private Empleado buscarEmpleado(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con id " + id));
    }

    private void copiarDatos(RegistroHorasRequestDTO dto, RegistroHoras registro) {
        registro.setTarea(buscarTarea(dto.getTareaId()));
        registro.setEmpleado(buscarEmpleado(dto.getEmpleadoId()));
        registro.setHorasTrabajadas(dto.getHorasTrabajadas());
        registro.setFecha(dto.getFecha());
    }

    private RegistroHorasResponseDTO aDTO(RegistroHoras r) {
        return new RegistroHorasResponseDTO(r.getId(), r.getTarea().getId(),
                r.getEmpleado().getId(), r.getHorasTrabajadas(), r.getFecha());
    }
}