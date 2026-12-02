package com.atzin.pedidos_api.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.atzin.pedidos_api.Service.SaludoService;

@RestController
@RequestMapping("/api")
public class SaludoController {
    private final SaludoService saludoService;

    public SaludoController(SaludoService saludoService) {
        this.saludoService = saludoService;
    }
    

    @GetMapping("saludo")
    public String saludar(@RequestParam String nombre) {
        return saludoService.saludar(nombre);
    }
    
}
