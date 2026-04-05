package fes.aragon.apiLibros.service; // Revisa que coincida con la carpeta

import fes.aragon.apiLibros.model.Libro; // Importa la clase Libro
import fes.aragon.apiLibros.repositor.LibroRepository; // Importa el repositorio
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository repository;

    public List<Libro> listarTodos() {
        return repository.findAll();
    }

    public Optional<Libro> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Libro guardar(Libro libro) {
        return repository.save(libro);
    }

    public Libro actualizar(Long id, Libro detallesLibro) {
        Libro libro = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));

        libro.setTitulo(detallesLibro.getTitulo());
        libro.setAutor(detallesLibro.getAutor());
        libro.setEditorial(detallesLibro.getEditorial());
        libro.setCorreoEditorial(detallesLibro.getCorreoEditorial());
        libro.setPrecio(detallesLibro.getPrecio());
        libro.setGenero(detallesLibro.getGenero());

        return repository.save(libro);
    }

    public Libro actualizarParcial(Long id, Map<String, Object> campos) {
        Libro libro = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        campos.forEach((llave, valor) -> {
            switch (llave) {
                case "titulo" -> libro.setTitulo((String) valor);
                case "precio" -> libro.setPrecio(Double.parseDouble(valor.toString()));
                case "correoEditorial" -> libro.setCorreoEditorial((String) valor);
                // Agregar más casos según necesidad
            }
        });
        return repository.save(libro);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}