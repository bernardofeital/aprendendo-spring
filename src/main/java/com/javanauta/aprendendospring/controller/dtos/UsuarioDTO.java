package com.javanauta.aprendendospring.controller.dtos;

import com.javanauta.aprendendospring.business.UsuarioService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class UsuarioDTO {

    private UsuarioService usuarioService;

    private String email;

    private String senha;
}
