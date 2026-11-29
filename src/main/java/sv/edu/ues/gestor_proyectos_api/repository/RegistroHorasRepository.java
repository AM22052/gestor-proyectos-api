package sv.edu.ues.gestor_proyectos_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sv.edu.ues.gestor_proyectos_api.entity.RegistroHoras;

public interface RegistroHorasRepository extends JpaRepository<RegistroHoras, Long> {

    @Query("SELECT SUM(r.horasTrabajadas) FROM RegistroHoras r WHERE r.tarea.id = :tareaId")
    Double totalHorasPorTarea(@Param("tareaId") Long tareaId);

    @Query("SELECT SUM(r.horasTrabajadas) FROM RegistroHoras r WHERE r.tarea.proyecto.id = :proyectoId")
    Double totalHorasPorProyecto(@Param("proyectoId") Long proyectoId);
}