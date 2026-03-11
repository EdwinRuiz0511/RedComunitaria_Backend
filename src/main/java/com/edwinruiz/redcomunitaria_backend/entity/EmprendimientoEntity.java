package com.edwinruiz.redcomunitaria_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "emprendimiento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmprendimientoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Emprendimiento;

    private String nombre;
    private String descripcion;
    private Double produccionEnergia;
    private Double consumoEnergia;
    private Integer año;

    @ManyToOne
    @JoinColumn(name = "id_Usuarios")
    private UsuarioEntity usuarioEnt;

    @ManyToOne
    @JoinColumn(name = "id_TipoEmprendimiento") //FK
    private TipoEmprendimientoEntity tipoEmprendimientoEnt;

}
