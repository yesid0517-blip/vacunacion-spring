package co.sena.cimm.adso.vacunacion.repository;

import co.sena.cimm.adso.vacunacion.model.Vacuna;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface VacunaRepository extends JpaRepository<Vacuna, Integer> {

    // Busca vacuna por lote y nombre a la vez
    // Spring genera: SELECT * FROM vacunas WHERE lote = ? AND nombre = ?
    Optional<Vacuna> findByLoteAndNombre(String lote, String nombre);

    // Vacunas que NO han vencido (fecha_vencimiento posterior a hoy)
    // Spring genera: SELECT * FROM vacunas WHERE fecha_vencimiento > ?
    List<Vacuna> findByFechaVencimientoAfter(LocalDate fecha);

    // Spring genera: SELECT * FROM vacunas WHERE laboratorio = ?
    List<Vacuna> findByLaboratorio(String laboratorio);
}