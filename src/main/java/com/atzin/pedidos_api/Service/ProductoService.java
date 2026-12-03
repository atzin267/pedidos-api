package com.atzin.pedidos_api.Service;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.HashMap;
import com.atzin.pedidos_api.Model.Producto;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

@Service 
public class ProductoService {
    private final Map<Long, Producto> productos = new HashMap<>();
    private Long siguienteId = 1L;
    public List<Producto> listar() {
        return new ArrayList<>(productos.values());
    }
    public Optional<Producto> obtenerPorId(Long id) {
        return Optional.ofNullable(productos.get(id));
    }
    public Producto crear(Producto producto) {
        Long id = siguienteId++;
        Producto nuevoProducto = new Producto(id, producto.nombre(), producto.precio());
        productos.put(id, nuevoProducto);
        return nuevoProducto;
    }
    public Producto actualizar(Long id, Producto producto) {
        if (productos.containsKey(id)) {
            Producto productoActualizado = new Producto(id, producto.nombre(), producto.precio());
            productos.put(id, productoActualizado);
            return productoActualizado;
        } else {
            throw new IllegalArgumentException("Producto con ID " + id + " no encontrado.");
        } 
    }
    public void eliminar(Long id) {
        if (productos.containsKey(id)) {
            productos.remove(id);
        } else {
            throw new IllegalArgumentException("Producto con ID " + id + " no encontrado.");
        }
    }

    
}
