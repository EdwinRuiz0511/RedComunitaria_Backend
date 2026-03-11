package com.edwinruiz.redcomunitaria_backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pais")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaisEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Pais;
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "id_Region") //FK
    private RegionEntity regionEnt;

    @OneToMany(mappedBy = "paisEnt", cascade = CascadeType.ALL)
    @JsonIgnore
    List<UsuarioEntity> usuarioEnt = new ArrayList<>();

}
