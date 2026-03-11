package com.edwinruiz.redcomunitaria_backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "region")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Region;
    private String nombre;

    @OneToMany(mappedBy = "regionEnt", cascade = CascadeType.ALL)
    @JsonIgnore
    List<PaisEntity> paisEnt = new ArrayList<>();
}
