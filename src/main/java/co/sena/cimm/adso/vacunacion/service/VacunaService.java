package co.sena.cimm.adso.vacunacion.service;

import co.sena.cimm.adso.vacunacion.model.Vacuna;
import co.sena.cimm.adso.vacunacion.repository.VacunaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class VacunaService {

    private final VacunaRepository vacunaRepository;

    public VacunaService(VacunaRepository vacunaRepository) {
        this.vacunaRepository = vacunaRepository;
    }

    @Transactional(readOnly = true)
    public List<Vacuna> listarTodas() {
        return vacunaRepository.findAll()
                .stream()
                .sorted((a, b) -> a.getNombre().compareTo(b.getNombre()))
                .toList();
    }

    // Solo vacunas cuya fecha de vencimiento es posterior a hoy
    @Transactional(readOnly = true)
    public List<Vacuna> listarDisponibles() {
        return vacunaRepository.findByFechaVencimientoAfter(LocalDate.now());
    }

    @Transactional(readOnly = true)
    public Vacuna buscarPorId(Integer id) {
        return vacunaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Vacuna con ID " + id + " no encontrada"));
    }

    public Vacuna guardar(Vacuna vacuna) {
        return vacunaRepository.save(vacuna);
    }

    public void eliminar(Integer id) {
        if (!vacunaRepository.existsById(id))
            throw new RuntimeException("Vacuna no encontrada");
        vacunaRepository.deleteById(id);
    }
}