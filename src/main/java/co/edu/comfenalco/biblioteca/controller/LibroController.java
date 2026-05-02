package co.edu.comfenalco.biblioteca.controller;

import co.edu.comfenalco.biblioteca.dto.LibroDTO;
import co.edu.comfenalco.biblioteca.dto.ResumenDTO;
import co.edu.comfenalco.biblioteca.dto.ValorInventarioDTO;
import co.edu.comfenalco.biblioteca.service.LibroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/libros")
@RequiredArgsConstructor
public class LibroController {

    private final LibroService libroService;

    @GetMapping
    public ResponseEntity<List<LibroDTO>> listar() {
        return ResponseEntity.ok(libroService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibroDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<LibroDTO> crear(@Valid @RequestBody LibroDTO dto) {
        LibroDTO creado = libroService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibroDTO> actualizar(@PathVariable Long id,
                                               @Valid @RequestBody LibroDTO dto) {
        return ResponseEntity.ok(libroService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/genero/{genero}")
    public ResponseEntity<List<LibroDTO>> listarPorGenero(@PathVariable String genero) {
        return ResponseEntity.ok(libroService.listarPorGenero(genero));
    }

    @GetMapping("/mas-caro")
    public ResponseEntity<LibroDTO> masCaro() {
        return libroService.obtenerMasCaro()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/precio-promedio/{genero}")
    public ResponseEntity<Double> precioPromedio(@PathVariable String genero) {
        return ResponseEntity.ok(libroService.precioPromedioPorGenero(genero));
    }

    @GetMapping("/rango-precio")
    public ResponseEntity<List<LibroDTO>> rangoPrecio(@RequestParam Double min,
                                                      @RequestParam Double max) {
        return ResponseEntity.ok(libroService.filtrarPorRangoPrecio(min, max));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<LibroDTO>> buscar(@RequestParam String q) {
        return ResponseEntity.ok(libroService.buscarPorTituloOAutor(q));
    }

    @GetMapping("/autor/{autor}")
    public ResponseEntity<List<LibroDTO>> listarPorAutor(@PathVariable String autor) {
        return ResponseEntity.ok(libroService.listarPorAutor(autor));
    }

    @GetMapping("/resumen")
    public ResponseEntity<ResumenDTO> resumen() {
        return ResponseEntity.ok(libroService.obtenerResumen());
    }

    @GetMapping("/{id}/valor-inventario")
    public ResponseEntity<ValorInventarioDTO> valorInventario(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.calcularValorInventario(id));
    }
}
