package com.atzin.pedidos_api.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.atzin.pedidos_api.Model.Producto;


public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
}
