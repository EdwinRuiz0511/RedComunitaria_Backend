package com.edwinruiz.redcomunitaria_backend.service.impl;

import com.edwinruiz.redcomunitaria_backend.dto.UsuarioDTO;
import com.edwinruiz.redcomunitaria_backend.entity.UsuarioEntity;
import com.edwinruiz.redcomunitaria_backend.repository.IUsuarioRepository;
import com.edwinruiz.redcomunitaria_backend.service.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private IUsuarioRepository usuarioRepository;

    // Frontend → DTO → Entity → Base de datos
    private UsuarioEntity dtoToEntity(UsuarioDTO usuarioDTO) {
        UsuarioEntity usuarioEnt = new UsuarioEntity();
        usuarioEnt.setNombre(usuarioDTO.getNombre());
        usuarioEnt.setEmail(usuarioDTO.getEmail());

        return usuarioEnt;
    }

    // Base de datos → Entity → DTO → Frontend
    private UsuarioDTO entityToDto(UsuarioEntity usuarioEnt) {
        UsuarioDTO usuarioDtO = new UsuarioDTO();

        usuarioDtO.setId_Usuario(usuarioEnt.getId_Usuario());
        usuarioDtO.setNombre(usuarioEnt.getNombre());
        usuarioDtO.setEmail(usuarioEnt.getEmail());

        return usuarioDtO;
    }

    //-------------------------------------------------------------------------------------------------------------------------------------------------

    @Override
    public UsuarioDTO agregarUsuario(UsuarioDTO usuarioDto) {
        // dto -> entity
        UsuarioEntity usuarioEnt = usuarioRepository.save(dtoToEntity(usuarioDto));

        // entity -> dto
        UsuarioDTO respuestaDto = new UsuarioDTO();
        respuestaDto.setId_Usuario(usuarioEnt.getId_Usuario());
        respuestaDto.setNombre(usuarioEnt.getNombre());
        respuestaDto.setEmail(usuarioEnt.getEmail());

        return respuestaDto;
    }

    @Override
    public List<UsuarioDTO> listarUsuarios() {
        List<UsuarioEntity> listaUsuariosEnt = usuarioRepository.findAll();
        List<UsuarioDTO> listaUsuarioDto = new ArrayList<>();

        // ENTITY → DTO (uno por uno)
        for(UsuarioEntity usuarioEnt : listaUsuariosEnt) {
            UsuarioDTO usuarioDto = entityToDto(usuarioEnt);
            listaUsuarioDto.add(usuarioDto);
        }

        // // DTO → FRONTEND
        return listaUsuarioDto;
    }

    @Override
    public UsuarioDTO actualizarUsuario(Long id_Usuario, UsuarioDTO usuarioDto) {
        UsuarioEntity usuarioEnt = usuarioRepository.findById(id_Usuario)
                .orElseThrow(() -> new RuntimeException("Usuario con ID -> "+id_Usuario+" No encontrado"));

        // DTO → ENTITY (actualización)
        usuarioEnt.setNombre(usuarioDto.getNombre());
        usuarioEnt.setEmail(usuarioDto.getEmail());

        // ENTITY → BASE DE DATOS
        UsuarioEntity usuarioActualizado  = usuarioRepository.save(usuarioEnt);

        // ENTITY → DTO
        return entityToDto(usuarioActualizado);
    }

    @Override
    public void eliminarUsuario(Long id_Usuario) {
        // BASE DE DATOS → ENTITY
        // Se valida que el usuario exista antes de eliminar
        UsuarioEntity usuarioEnt = usuarioRepository.findById(id_Usuario).
                orElseThrow(() -> new RuntimeException("Usuario con ID -> "+ id_Usuario +" No encontrado"));

        // Se elimina el registro
        usuarioRepository.delete(usuarioEnt);
    }
}
