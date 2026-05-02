package co.edu.comfenalco.biblioteca.model;

import co.edu.comfenalco.biblioteca.validation.AnioPasadoOActual;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "libros", uniqueConstraints = @UniqueConstraint(name = "uk_libros_isbn", columnNames = "isbn"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 2, max = 150, message = "El título debe tener entre 2 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Size(min = 2, max = 100, message = "El autor debe tener entre 2 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String autor;

    @NotBlank(message = "El ISBN es obligatorio")
    @Column(nullable = false, unique = true)
    private String isbn;

    @NotBlank(message = "La editorial es obligatoria")
    @Column(nullable = false)
    private String editorial;

    @NotBlank(message = "El género es obligatorio")
    @Column(nullable = false)
    private String genero;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a 0")
    @Column(nullable = false)
    private Double precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Column(nullable = false)
    private Integer stock;

    @NotNull(message = "El año de publicación es obligatorio")
    @AnioPasadoOActual
    @Column(name = "anio_publicacion", nullable = false)
    private Integer anioPublicacion;

    @NotNull(message = "El número de páginas es obligatorio")
    @Positive(message = "Las páginas deben ser mayor a 0")
    @Column(nullable = false)
    private Integer paginas;

    @Builder.Default
    @Column(nullable = false)
    private Boolean disponible = true;

    @Column(columnDefinition = "TEXT")
    private String descripcion;
}
