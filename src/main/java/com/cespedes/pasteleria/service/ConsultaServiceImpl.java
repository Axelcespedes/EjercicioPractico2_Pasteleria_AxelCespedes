package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Postre;
import com.cespedes.pasteleria.repository.PostreRepository;
import com.cespedes.pasteleria.repository.VentaPostre;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ConsultaServiceImpl implements ConsultaService {

    private final PostreRepository postreRepository;

    public ConsultaServiceImpl(PostreRepository postreRepository) {
        this.postreRepository = postreRepository;
    }

    @Override
    public List<Postre> consultarPorCategoria(Integer idCategoria) {
        return postreRepository.findByCategoriaIdCategoriaAndActivoTrueOrderByNombreAsc(idCategoria);
    }

    @Override
    public List<Postre> consultarPorPrecio(BigDecimal minimo, BigDecimal maximo) {
        return postreRepository.buscarDisponiblesPorPrecio(minimo, maximo);
    }

    @Override
    public List<VentaPostre> consultarVentas(String texto) {
        return postreRepository.generarReporteVentas(texto);
    }
}
