package com.atzin.pedidos_api.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import com.atzin.pedidos_api.Model.Producto;
import com.atzin.pedidos_api.Service.ProductoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import com.atzin.pedidos_api.Dto.ProductoRequest;
import com.atzin.pedidos_api.Dto.ProductoResponse;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponse>> listar() {
        return ResponseEntity.ok(
                productoService.listar()
                        .stream()
                        .map(this::aResponse)
                        .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> obtenerPorId(@PathVariable Long id) {
        Optional<Producto> producto = productoService.obtenerPorId(id);
        return producto.map(this::aResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizar(@PathVariable Long id, @RequestBody ProductoRequest productoRequest) {
        try {
            Producto producto = new Producto(id, productoRequest.nombre(), productoRequest.precio());
            Producto productoActualizado = productoService.actualizar(id,  producto);
            return ResponseEntity.ok(aResponse(productoActualizado));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            productoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(@RequestBody ProductoRequest productoRequest) {
        Producto producto = new Producto(null, productoRequest.nombre(), productoRequest.precio());
        Producto nuevoProducto = productoService.crear(producto);
        ProductoResponse productoResponse = aResponse(nuevoProducto);
        return ResponseEntity.status(201).body(productoResponse);
    }

    private ProductoResponse aResponse(Producto producto) {
        return new ProductoResponse(producto.getId(), producto.getNombre(), producto.getPrecio());
    }

}
