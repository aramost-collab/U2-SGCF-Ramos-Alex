package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.MarcaRequest;
import com.uteq.sgcf.dto.MarcaResponse;
import com.uteq.sgcf.exception.RecursoDuplicadoException;
import com.uteq.sgcf.exception.RecursoNoEncontradoException;
import com.uteq.sgcf.exception.ReglaNegocioException;
import com.uteq.sgcf.model.Marca;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Lógica de negocio de Marca.
 * Los datos se guardan en memoria con un HashMap (no hay base de datos).
 * Los métodos son synchronized porque HashMap no es seguro ante accesos concurrentes.
 */
@Service
public class MarcaServiceImpl implements MarcaService {

    private final Map<Long, Marca> almacen = new HashMap<>();
    private final AtomicLong secuencia = new AtomicLong(0);

    public MarcaServiceImpl() {
        // Datos iniciales para que la vista Thymeleaf y las pruebas tengan información.
        crear("Samsung", "Corea del Sur", "Electrónica de consumo y electrodomésticos",
                "Tecnología", "https://www.samsung.com", LocalDate.of(2024, 1, 15), true);
        crear("Sony", "Japón", "Audio, video y videojuegos",
                "Tecnología", "https://www.sony.com", LocalDate.of(2024, 3, 2), false);
    }

    @Override
    public synchronized List<MarcaResponse> listar() {
        return almacen.values().stream()
                .sorted(Comparator.comparing(Marca::getId))
                .map(this::aResponse)
                .toList();
    }

    @Override
    public synchronized MarcaResponse obtenerPorId(Long id) {
        return aResponse(buscar(id));
    }

    @Override
    public synchronized MarcaResponse registrar(MarcaRequest request) {
        validarNombreUnico(request.nombre(), null);   // Regla: no duplicados
        Marca marca = crear(
                request.nombre().trim(),
                request.paisOrigen(),
                request.descripcion(),
                request.categoria(),
                request.sitioWeb(),
                request.fechaRegistro() != null ? request.fechaRegistro() : LocalDate.now(),
                request.activa() != null ? request.activa() : Boolean.TRUE);
        return aResponse(marca);
    }

    @Override
    public synchronized MarcaResponse actualizar(Long id, MarcaRequest request) {
        Marca marca = buscar(id);
        validarNombreUnico(request.nombre(), id);     // Regla: no duplicados (excluyendo a sí misma)
        marca.setNombre(request.nombre().trim());
        marca.setPaisOrigen(request.paisOrigen());
        marca.setDescripcion(request.descripcion());
        marca.setCategoria(request.categoria());
        marca.setSitioWeb(request.sitioWeb());
        if (request.fechaRegistro() != null) {
            marca.setFechaRegistro(request.fechaRegistro());
        }
        if (request.activa() != null) {
            marca.setActiva(request.activa());
        }
        return aResponse(marca);
    }

    @Override
    public synchronized void eliminar(Long id) {
        Marca marca = buscar(id);
        // Regla de negocio adicional: no se puede eliminar una marca activa.
        if (Boolean.TRUE.equals(marca.getActiva())) {
            throw new ReglaNegocioException(
                    "No se puede eliminar la marca '" + marca.getNombre()
                            + "' porque está activa. Desactívela primero (activa=false).");
        }
        almacen.remove(id);
    }

    // ---------------------- métodos auxiliares ----------------------

    private Marca crear(String nombre, String pais, String descripcion, String categoria,
                        String sitioWeb, LocalDate fecha, Boolean activa) {
        Long id = secuencia.incrementAndGet();         // Generación automática de identificadores
        Marca marca = new Marca(id, nombre, pais, descripcion, fecha, activa, sitioWeb, categoria);
        almacen.put(id, marca);
        return marca;
    }

    private Marca buscar(Long id) {
        Marca marca = almacen.get(id);
        if (marca == null) {
            throw new RecursoNoEncontradoException("No existe una marca con id " + id);
        }
        return marca;
    }

    private void validarNombreUnico(String nombre, Long idExcluido) {
        boolean existe = almacen.values().stream()
                .filter(m -> idExcluido == null || !m.getId().equals(idExcluido))
                .anyMatch(m -> m.getNombre().equalsIgnoreCase(nombre.trim()));
        if (existe) {
            throw new RecursoDuplicadoException("Ya existe una marca con el nombre '" + nombre.trim() + "'");
        }
    }

    private MarcaResponse aResponse(Marca m) {
        return new MarcaResponse(m.getId(), m.getNombre(), m.getPaisOrigen(), m.getDescripcion(),
                m.getFechaRegistro(), m.getActiva(), m.getSitioWeb(), m.getCategoria());
    }
}
