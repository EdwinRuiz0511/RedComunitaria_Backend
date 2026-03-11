package com.edwinruiz.redcomunitaria_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioDTO {

    private Long id_Usuario;
    private String nombre;
    private String email;
}
