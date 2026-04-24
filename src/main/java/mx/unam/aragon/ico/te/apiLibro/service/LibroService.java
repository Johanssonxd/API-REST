package mx.unam.aragon.ico.te.apiLibro.service;

import mx.unam.aragon.ico.te.apiLibro.modelo.Libro;
import mx.unam.aragon.ico.te.apiLibro.repo.LibroRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepo libroRepository;

    // SELECCIONAR TODOS - GET
    public List<Libro> obtenerTodos() {
        return libroRepository.findAll();
    }

    // SELECCIONAR POR ID - GET
    public Optional<Libro> obtenerPorId(Long id) {
        return libroRepository.findById(id);
    }

    // INSERTAR - POST
    public Libro guardar(Libro libro) {
        return libroRepository.save(libro);
    }

    // ACTUALIZAR COMPLETO - PUT
    public Libro actualizar(Long id, Libro libroActualizado) {
        return libroRepository.findById(id).map(libroExistente -> {
            libroExistente.setTitulo(libroActualizado.getTitulo());
            libroExistente.setAutor(libroActualizado.getAutor());
            libroExistente.setEditorial(libroActualizado.getEditorial());
            libroExistente.setCorreoEditorial(libroActualizado.getCorreoEditorial());
            libroExistente.setPrecio(libroActualizado.getPrecio());
            libroExistente.setGenero(libroActualizado.getGenero());

            // Guardar el libro modificado, UPDATE en la base de datos
            return libroRepository.save(libroExistente);
        }).orElseThrow(() -> new RuntimeException("Error: No se encontró el libro con el ID proporcionado."));
    }

    // ACTUALIZAR PARCIAL - PATCH
    public Libro actualizarParcial(Long id, Libro actualizaciones) {
        return libroRepository.findById(id).map(libroExistente -> {
            if (actualizaciones.getTitulo() != null) {
                libroExistente.setTitulo(actualizaciones.getTitulo());
            }
            if (actualizaciones.getAutor() != null) {
                libroExistente.setAutor(actualizaciones.getAutor());
            }
            if (actualizaciones.getEditorial() != null) {
                libroExistente.setEditorial(actualizaciones.getEditorial());
            }
            if (actualizaciones.getCorreoEditorial() != null) {
                libroExistente.setCorreoEditorial(actualizaciones.getCorreoEditorial());
            }
            if (actualizaciones.getPrecio() != null) {
                libroExistente.setPrecio(actualizaciones.getPrecio());
            }
            if (actualizaciones.getGenero() != null) {
                libroExistente.setGenero(actualizaciones.getGenero());
            }

            return libroRepository.save(libroExistente);
        }).orElseThrow(() -> new RuntimeException("Error: No se encontró el libro con el ID proporcionado para actualizar."));
    }

    // ELIMINAR - DELETE
    public void eliminar(Long id) {
        if (libroRepository.existsById(id)) {
            libroRepository.deleteById(id);
        } else {
            throw new RuntimeException("Error: No se puede eliminar. El libro no existe.");
        }
    }
}