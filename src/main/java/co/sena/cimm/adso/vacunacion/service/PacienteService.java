package co.sena.cimm.adso.vacunacion.service;

import co.sena.cimm.adso.vacunacion.model.Paciente;
import co.sena.cimm.adso.vacunacion.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

// @Service le dice a Spring que esta clase contiene lógica de negocio
// Spring la registra y la inyecta automáticamente donde se necesite
@Service
@Transactional
public class PacienteService {

    // Inyección por constructor — la forma correcta en Spring
    // Spring inyecta automáticamente PacienteRepository sin hacer "new"
    // En Servlets hacías: PacienteDAO dao = new PacienteDAO() — aquí no
    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    // readOnly=true le dice a la BD que es solo lectura — más eficiente
    @Transactional(readOnly = true)
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll()
                .stream()
                .sorted((a, b) -> a.getApellidos().compareTo(b.getApellidos()))
                .toList();
    }

    @Transactional(readOnly = true)
    public Paciente buscarPorId(Integer id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Paciente con ID " + id + " no encontrado"));
    }

    @Transactional(readOnly = true)
    public Optional<Paciente> buscarPorDocumento(String documento) {
        return pacienteRepository.findByDocumento(documento);
    }

    public Paciente guardar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public void eliminar(Integer id) {
        if (!pacienteRepository.existsById(id))
            throw new RuntimeException("Paciente no encontrado");
        pacienteRepository.deleteById(id);
    }
}