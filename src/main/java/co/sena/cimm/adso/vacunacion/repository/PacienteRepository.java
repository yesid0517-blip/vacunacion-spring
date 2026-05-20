package co.sena.cimm.adso.vacunacion.repository;

import co.sena.cimm.adso.vacunacion.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

// JpaRepository<Paciente, Long> significa:
// - Paciente → la entidad que maneja
// - Long → el tipo del ID (el id de Paciente es Long)
// Con solo esto ya tienes: save, findById, findAll, 
// deleteById, count, existsById — sin escribir una sola línea de SQL
@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Integer> {

    // Spring genera: SELECT * FROM pacientes WHERE documento = ?
    Optional<Paciente> findByDocumento(String documento);

    // Spring genera: SELECT * FROM pacientes WHERE 
    // UPPER(nombres) LIKE UPPER('%texto%') 
    // OR UPPER(apellidos) LIKE UPPER('%texto%')
    List<Paciente> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(
        String nombres, String apellidos
    );
}