package mx.unam.aragon.ico.te.apiLibro.controlador;

import mx.unam.aragon.ico.te.apiLibro.modelo.Libro;
import mx.unam.aragon.ico.te.apiLibro.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    // GET TODOS
    @GetMapping
    public ResponseEntity<List<Libro>> obtenerTodos() {
        List<Libro> libros = libroService.obtenerTodos();
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }

    // GET POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        return libroService.obtenerPorId(id)
                .map(libro -> new ResponseEntity<>(libro, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // POST (Insertar)
    @PostMapping
    public ResponseEntity<Libro> crearLibro(@Valid @RequestBody Libro libro) {
        Libro nuevoLibro = libroService.guardar(libro);
        return new ResponseEntity<>(nuevoLibro, HttpStatus.CREATED);
    }

    // PUT (Actualizar completo)
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarLibro(@PathVariable Long id, @Valid @RequestBody Libro libro) {
        Libro libroActualizado = libroService.actualizar(id, libro);
        return new ResponseEntity<>(libroActualizado, HttpStatus.OK);
    }

    // PATCH (Actualizar parcial)
    @PatchMapping("/{id}")
    public ResponseEntity<Libro> actualizarParcialLibro(@PathVariable Long id, @RequestBody Libro libro) {
        Libro libroActualizado = libroService.actualizarParcial(id, libro);
        return new ResponseEntity<>(libroActualizado, HttpStatus.OK);
    }

    // DELETE (Eliminar)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
        libroService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
