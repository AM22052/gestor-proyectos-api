package sv.edu.ues.gestor_proyectos_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import sv.edu.ues.gestor_proyectos_api.dto.ProyectoRequestDTO;
import sv.edu.ues.gestor_proyectos_api.dto.ProyectoResponseDTO;
import sv.edu.ues.gestor_proyectos_api.entity.Proyecto;
import sv.edu.ues.gestor_proyectos_api.exception.ResourceNotFoundException;
import sv.edu.ues.gestor_proyectos_api.repository.ProyectoRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProyectoServiceTest {

    @Mock
    private ProyectoRepository proyectoRepository;

    @InjectMocks
    private ProyectoService proyectoService;

    @Test
    void listar_devuelveTodosLosProyectos() {
        Proyecto p = new Proyecto(1L, "Inventario", "Demo", LocalDate.of(2026, 11, 1));
        when(proyectoRepository.findAll()).thenReturn(List.of(p));

        List<ProyectoResponseDTO> resultado = proyectoService.listar();

        assertEquals(1, resultado.size());
        assertEquals("Inventario", resultado.get(0).getNombre());
    }

    @Test
    void obtenerPorId_existente_devuelveElProyecto() {
        Proyecto p = new Proyecto(1L, "Inventario", "Demo", LocalDate.of(2026, 11, 1));
        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(p));

        ProyectoResponseDTO resultado = proyectoService.obtenerPorId(1L);

        assertEquals(1L, resultado.getId());
        assertEquals("Inventario", resultado.getNombre());
    }

    @Test
    void obtenerPorId_inexistente_lanzaResourceNotFoundException() {
        when(proyectoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> proyectoService.obtenerPorId(99L));
    }

    @Test
    void crear_guardaYDevuelveElProyecto() {
        ProyectoRequestDTO dto = new ProyectoRequestDTO("Inventario", "Demo", LocalDate.of(2026, 11, 1));
        when(proyectoRepository.save(any(Proyecto.class))).thenAnswer(inv -> {
            Proyecto p = inv.getArgument(0);
            p.setId(5L);
            return p;
        });

        ProyectoResponseDTO resultado = proyectoService.crear(dto);

        assertEquals(5L, resultado.getId());
        assertEquals("Inventario", resultado.getNombre());
        verify(proyectoRepository, times(1)).save(any(Proyecto.class));
    }

    @Test
    void eliminar_inexistente_lanzaExcepcionYNoBorra() {
        when(proyectoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> proyectoService.eliminar(99L));
        verify(proyectoRepository, never()).delete(any(Proyecto.class));
    }
}
