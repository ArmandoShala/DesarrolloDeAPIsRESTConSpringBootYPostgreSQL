package co.edu.comfenalco.biblioteca.dto;

import co.edu.comfenalco.biblioteca.validation.AnioPasadoOActual;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibroDTO {

    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 2, max = 150, message = "El título debe tener entre 2 y 150 caracteres")
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Size(min = 2, max = 100, message = "El autor debe tener entre 2 y 100 caracteres")
    private String autor;

    @NotBlank(message = "El ISBN es obligatorio")
    private String isbn;

    @NotBlank(message = "La editorial es obligatoria")
    private String editorial;

    @NotBlank(message = "El género es obligatorio")
    private String genero;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a 0")
    private Double precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @NotNull(message = "El año de publicación es obligatorio")
    @AnioPasadoOActual
    private Integer anioPublicacion;

    @NotNull(message = "El número de páginas es obligatorio")
    @Positive(message = "Las páginas deben ser mayor a 0")
    private Integer paginas;

    private Boolean disponible;

    private String descripcion;
}
