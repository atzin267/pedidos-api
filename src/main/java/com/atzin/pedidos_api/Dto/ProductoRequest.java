package com.atzin.pedidos_api.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
@NotBlank(message = "El nombre es obligatorio")
@Positive(message = "El precio debe ser mayor que cero")

public record ProductoRequest(@NotBlank String  nombre, @Positive double precio) {

}
