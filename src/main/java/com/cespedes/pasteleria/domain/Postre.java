package com.cespedes.pasteleria.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "postre")
public class Postre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_postre")
    private Integer idPostre;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private CategoriaPostre categoria;

    @NotBlank
    @Size(max = 60)
    private String nombre;

    @Size(max = 200)
    private String descripcion;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal precio;

    @Min(0)
    private int existencias;

    private boolean activo = true;

}
