package co.edu.comfenalco.biblioteca.mapper;

import co.edu.comfenalco.biblioteca.dto.LibroDTO;
import co.edu.comfenalco.biblioteca.model.Libro;
import org.springframework.stereotype.Component;

@Component
public class LibroMapper {

    public Libro toEntity(LibroDTO dto) {
        return Libro.builder()
                .titulo(dto.getTitulo())
                .autor(dto.getAutor())
                .isbn(dto.getIsbn())
                .editorial(dto.getEditorial())
                .genero(dto.getGenero())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .anioPublicacion(dto.getAnioPublicacion())
                .paginas(dto.getPaginas())
                .disponible(dto.getDisponible() == null ? Boolean.TRUE : dto.getDisponible())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public void updateEntity(Libro entity, LibroDTO dto) {
        entity.setTitulo(dto.getTitulo());
        entity.setAutor(dto.getAutor());
        entity.setIsbn(dto.getIsbn());
        entity.setEditorial(dto.getEditorial());
        entity.setGenero(dto.getGenero());
        entity.setPrecio(dto.getPrecio());
        entity.setStock(dto.getStock());
        entity.setAnioPublicacion(dto.getAnioPublicacion());
        entity.setPaginas(dto.getPaginas());
        entity.setDisponible(dto.getDisponible() == null ? Boolean.TRUE : dto.getDisponible());
        entity.setDescripcion(dto.getDescripcion());
    }
}
