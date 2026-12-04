package com.atzin.pedidos_api.Service;
import org.springframework.stereotype.Service;
import com.atzin.pedidos_api.Model.Producto;
import java.util.List;
import java.util.Optional;
import com.atzin.pedidos_api.Repository.ProductoRepository;

@Service 
public class ProductoService {
private final ProductoRepository productoRepository;
public ProductoService(ProductoRepository productoRepository) {
    this.productoRepository = productoRepository;
}
    public List<Producto> listar() {
    return productoRepository.findAll();
    }
    public Optional<Producto> obtenerPorId(Long id) {
    return productoRepository.findById(id);
    }
    public Producto crear(Producto producto) {
        return productoRepository.save(producto);
    }
    public Producto actualizar(Long id, Producto producto) {
        return productoRepository.findById(id)
                .map(productoExistente -> {
                    productoExistente.setNombre(producto.getNombre());
                    productoExistente.setPrecio(producto.getPrecio());
                    return productoRepository.save(productoExistente);
                })
                .orElseThrow(() -> new IllegalArgumentException("Producto con ID " + id + " no encontrado."));
    }
    public void eliminar(Long id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Producto con ID " + id + " no encontrado.");
        }
    }

    
}
