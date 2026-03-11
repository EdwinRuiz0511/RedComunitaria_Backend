package com.edwinruiz.redcomunitaria_backend.controller;

import com.edwinruiz.redcomunitaria_backend.dto.UsuarioDTO;
import com.edwinruiz.redcomunitaria_backend.service.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private IUsuarioService usuarioService;

    @PostMapping("/crearUsuario")
    public ResponseEntity<UsuarioDTO> guardarUsuario(@RequestBody UsuarioDTO usuarioDto) {
        return ResponseEntity.ok().body(usuarioService.agregarUsuario(usuarioDto));
    }

    @GetMapping("/listarUsuario")
    public ResponseEntity<List<UsuarioDTO>> listarUsuarios() {
        List<UsuarioDTO> usuarioDto = usuarioService.listarUsuarios();

        return ResponseEntity.ok(usuarioDto);
    }

    @PutMapping("/actualizarUsuario/{idUsuario}")
    public ResponseEntity<?> actualizarUsuario(@PathVariable Long idUsuario, @RequestBody UsuarioDTO usuarioDto) {
        try {
            UsuarioDTO usuarioActualizado = usuarioService.actualizarUsuario(idUsuario, usuarioDto);
            return ResponseEntity.ok(usuarioActualizado);

        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: "+e.getMessage());
        }
    }

    @DeleteMapping("/eliminar/{idUsuario}")
    public ResponseEntity<String> eliminarUsuario (@PathVariable Long idUsuario) {
        try {
            usuarioService.eliminarUsuario(idUsuario);
            return ResponseEntity.noContent().build();
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: "+e.getMessage());
        }
    }
}
