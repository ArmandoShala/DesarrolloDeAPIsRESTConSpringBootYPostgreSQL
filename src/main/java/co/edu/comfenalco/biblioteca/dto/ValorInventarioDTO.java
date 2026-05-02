package co.edu.comfenalco.biblioteca.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ValorInventarioDTO {

    private String titulo;
    private Integer stock;
    private Double precio;
    private Double valorTotal;
}
