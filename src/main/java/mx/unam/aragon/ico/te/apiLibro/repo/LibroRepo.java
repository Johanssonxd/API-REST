package mx.unam.aragon.ico.te.apiLibro.repo;

import mx.unam.aragon.ico.te.apiLibro.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepo extends JpaRepository<Libro, Long> {

}