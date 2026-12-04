package com.cespedes.pasteleria.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categoria_postre")
public class CategoriaPostre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Integer idCategoria;

    @NotBlank
    @Size(max = 40)
    private String nombre;

    @Size(max = 150)
    private String descripcion;

    private boolean activo = true;

    @OneToMany(mappedBy = "categoria")
    private List<Postre> postres = new ArrayList<>();
}
