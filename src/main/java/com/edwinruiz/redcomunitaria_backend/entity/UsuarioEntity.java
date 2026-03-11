package com.edwinruiz.redcomunitaria_backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Usuario;

    private String nombre;
    private String email;
    private String password;

    @ManyToOne
    @JoinColumn(name = "id_Pais")
    private PaisEntity paisEnt;

    @OneToMany(mappedBy = "usuarioEnt", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<EmprendimientoEntity> emprendimientoEnt = new ArrayList<>();


}
