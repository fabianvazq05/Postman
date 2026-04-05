package fes.aragon.apiLibros.repositor;

// Import corregido:
import fes.aragon.apiLibros.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}