package co.edu.comfenalco.biblioteca.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumenDTO {

    private Long totalLibros;
    private Double precioPromedio;
    private Double precioMaximo;
    private Double precioMinimo;
    private Long totalUnidadesEnStock;
    private String generoConMasLibros;
}
