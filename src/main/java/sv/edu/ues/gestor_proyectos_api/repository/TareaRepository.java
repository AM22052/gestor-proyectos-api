package sv.edu.ues.gestor_proyectos_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sv.edu.ues.gestor_proyectos_api.entity.Tarea;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByProyectoId(Long proyectoId);
}