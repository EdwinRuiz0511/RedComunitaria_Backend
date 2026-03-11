package com.edwinruiz.redcomunitaria_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmprendimientoDTO {

    private Long id_Emprendimiento;

    private String nombre;
    private String descripcion;

    private Double produccionEnergia;
    private Double consumoEnergia;
    private Integer año;
}
