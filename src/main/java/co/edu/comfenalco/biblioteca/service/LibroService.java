package co.edu.comfenalco.biblioteca.service;

import co.edu.comfenalco.biblioteca.dto.LibroDTO;
import co.edu.comfenalco.biblioteca.dto.ResumenDTO;
import co.edu.comfenalco.biblioteca.dto.ValorInventarioDTO;
import co.edu.comfenalco.biblioteca.exception.IsbnDuplicadoException;
import co.edu.comfenalco.biblioteca.exception.LibroNotFoundException;
import co.edu.comfenalco.biblioteca.mapper.LibroMapper;
import co.edu.comfenalco.biblioteca.model.Libro;
import co.edu.comfenalco.biblioteca.repository.LibroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LibroService {

    private final LibroRepository libroRepository;
    private final LibroMapper libroMapper;

    @Transactional(readOnly = true)
    public List<LibroDTO> listarTodos() {
        return libroRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public LibroDTO obtenerPorId(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new LibroNotFoundException(id));
        return toDTO(libro);
    }

    @Transactional
    public LibroDTO crear(LibroDTO dto) {
        if (libroRepository.existsByIsbn(dto.getIsbn())) {
            throw new IsbnDuplicadoException(dto.getIsbn());
        }
        Libro entidad = libroMapper.toEntity(dto);
        Libro guardado = libroRepository.save(entidad);
        return toDTO(guardado);
    }

    @Transactional
    public LibroDTO actualizar(Long id, LibroDTO dto) {
        Libro existente = libroRepository.findById(id)
                .orElseThrow(() -> new LibroNotFoundException(id));

        if (!existente.getIsbn().equals(dto.getIsbn())
                && libroRepository.existsByIsbn(dto.getIsbn())) {
            throw new IsbnDuplicadoException(dto.getIsbn());
        }

        libroMapper.updateEntity(existente, dto);
        Libro guardado = libroRepository.save(existente);
        return toDTO(guardado);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new LibroNotFoundException(id);
        }
        libroRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<LibroDTO> listarPorGenero(String genero) {
        return libroRepository.findByGeneroIgnoreCase(genero).stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<LibroDTO> obtenerMasCaro() {
        return libroRepository.findFirstByOrderByPrecioDesc().map(this::toDTO);
    }

    @Transactional(readOnly = true)
    public Double precioPromedioPorGenero(String genero) {
        Double promedio = libroRepository.findPrecioPromedioByGenero(genero);
        if (promedio == null) {
            return 0.0;
        }
        return redondearDosDecimales(promedio);
    }

    @Transactional(readOnly = true)
    public List<LibroDTO> filtrarPorRangoPrecio(Double min, Double max) {
        return libroRepository.findByPrecioBetween(min, max).stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<LibroDTO> buscarPorTituloOAutor(String q) {
        return libroRepository.buscarPorTituloOAutor(q).stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<LibroDTO> listarPorAutor(String autor) {
        return libroRepository.findByAutorIgnoreCase(autor).stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResumenDTO obtenerResumen() {
        long totalLibros = libroRepository.count();
        Double precioPromedio = libroRepository.findPrecioPromedioGlobal();
        Double precioMaximo = libroRepository.findPrecioMaximo();
        Double precioMinimo = libroRepository.findPrecioMinimo();
        Long totalStock = libroRepository.findTotalUnidadesEnStock();
        List<String> generos = libroRepository.findGenerosOrdenadosPorCantidad();
        String generoConMasLibros = generos.isEmpty() ? null : generos.get(0);

        return ResumenDTO.builder()
                .totalLibros(totalLibros)
                .precioPromedio(precioPromedio == null ? 0.0 : redondearDosDecimales(precioPromedio))
                .precioMaximo(precioMaximo == null ? 0.0 : precioMaximo)
                .precioMinimo(precioMinimo == null ? 0.0 : precioMinimo)
                .totalUnidadesEnStock(totalStock == null ? 0L : totalStock)
                .generoConMasLibros(generoConMasLibros)
                .build();
    }

    @Transactional(readOnly = true)
    public ValorInventarioDTO calcularValorInventario(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new LibroNotFoundException(id));

        double valorTotal = libro.getPrecio() * libro.getStock();

        return ValorInventarioDTO.builder()
                .titulo(libro.getTitulo())
                .stock(libro.getStock())
                .precio(libro.getPrecio())
                .valorTotal(redondearDosDecimales(valorTotal))
                .build();
    }

    private double redondearDosDecimales(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    LibroDTO toDTO(Libro libro) {
        return LibroDTO.builder()
                .id(libro.getId())
                .titulo(libro.getTitulo())
                .autor(libro.getAutor())
                .isbn(libro.getIsbn())
                .editorial(libro.getEditorial())
                .genero(libro.getGenero())
                .precio(libro.getPrecio())
                .stock(libro.getStock())
                .anioPublicacion(libro.getAnioPublicacion())
                .paginas(libro.getPaginas())
                .disponible(libro.getDisponible())
                .descripcion(libro.getDescripcion())
                .build();
    }
}
