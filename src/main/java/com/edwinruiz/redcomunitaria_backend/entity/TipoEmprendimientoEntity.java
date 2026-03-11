package com.edwinruiz.redcomunitaria_backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
        import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tipo_emprendimiento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoEmprendimientoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_TipoEmprendimiento;
    private String nombre;

    @OneToMany(mappedBy = "tipoEmprendimientoEnt", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<EmprendimientoEntity> emprendimientoEnt = new ArrayList<>();

}
