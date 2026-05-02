package co.edu.comfenalco.biblioteca.repository;

import co.edu.comfenalco.biblioteca.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    boolean existsByIsbn(String isbn);

    List<Libro> findByGeneroIgnoreCase(String genero);

    List<Libro> findByAutorIgnoreCase(String autor);

    Optional<Libro> findFirstByOrderByPrecioDesc();

    List<Libro> findByPrecioBetween(Double min, Double max);

    @Query("SELECT AVG(l.precio) FROM Libro l WHERE LOWER(l.genero) = LOWER(:genero)")
    Double findPrecioPromedioByGenero(@Param("genero") String genero);

    @Query("SELECT l FROM Libro l " +
            "WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :q, '%')) " +
            "   OR LOWER(l.autor)  LIKE LOWER(CONCAT('%', :q, '%'))")
    List<Libro> buscarPorTituloOAutor(@Param("q") String q);

    @Query("SELECT COALESCE(AVG(l.precio), 0) FROM Libro l")
    Double findPrecioPromedioGlobal();

    @Query("SELECT COALESCE(MAX(l.precio), 0) FROM Libro l")
    Double findPrecioMaximo();

    @Query("SELECT COALESCE(MIN(l.precio), 0) FROM Libro l")
    Double findPrecioMinimo();

    @Query("SELECT COALESCE(SUM(l.stock), 0) FROM Libro l")
    Long findTotalUnidadesEnStock();

    @Query("SELECT l.genero FROM Libro l GROUP BY l.genero ORDER BY COUNT(l) DESC")
    List<String> findGenerosOrdenadosPorCantidad();
}
