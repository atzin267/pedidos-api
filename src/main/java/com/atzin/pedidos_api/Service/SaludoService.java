package com.atzin.pedidos_api.Service;

import org.springframework.stereotype.Service;

@Service
public class SaludoService {
    public String saludar(String nombre) {
        return "Hola, " + nombre + "!";
    }
    
}
