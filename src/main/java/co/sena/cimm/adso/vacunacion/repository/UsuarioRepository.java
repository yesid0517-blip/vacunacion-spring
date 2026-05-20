package co.sena.cimm.adso.vacunacion.repository;

import co.sena.cimm.adso.vacunacion.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Para el login — busca por username
    // Spring genera: SELECT * FROM usuarios WHERE username = ?
    Optional<Usuario> findByUsername(String username);

    // Verifica si ya existe un usuario con ese documento
    // Spring genera: SELECT EXISTS(SELECT 1 FROM usuarios WHERE documento = ?)
    boolean existsByDocumento(String documento);
}