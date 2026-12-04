package com.cespedes.pasteleria.repository;

import com.cespedes.pasteleria.domain.Postre;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PostreRepository extends JpaRepository<Postre, Integer> {

    // Derivada
    List<Postre> findByCategoriaIdCategoriaAndActivoTrueOrderByNombreAsc(Integer idCategoria);

    // JPQL
    @Query("SELECT p FROM Postre p WHERE p.existencias > 0 "
            + "AND p.precio BETWEEN :minimo AND :maximo ORDER BY p.precio")
    List<Postre> buscarDisponiblesPorPrecio(@Param("minimo") BigDecimal minimo,
            @Param("maximo") BigDecimal maximo);

    // SQL nativa
    @Query(value = "SELECT p.nombre AS nombre, SUM(d.cantidad) AS unidades, "
            + "SUM(d.cantidad * d.precio_historico) AS monto "
            + "FROM detalle_pedido d JOIN postre p ON p.id_postre = d.id_postre "
            + "WHERE p.nombre LIKE CONCAT('%', :texto, '%') "
            + "GROUP BY p.id_postre, p.nombre ORDER BY monto DESC", nativeQuery = true)
    List<VentaPostre> generarReporteVentas(@Param("texto") String texto);
}