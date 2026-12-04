package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Postre;
import com.cespedes.pasteleria.repository.PostreRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PostreServiceImpl implements PostreService {

    private final PostreRepository postreRepository;

    public PostreServiceImpl(PostreRepository postreRepository) {
        this.postreRepository = postreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Postre> listarPostres() {
        return postreRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Postre buscarPostre(Integer idPostre) {
        return postreRepository.findById(idPostre).orElseThrow();
    }

    @Override
    @Transactional
    public void guardarPostre(Postre postre) {
        postreRepository.save(postre);
    }

    @Override
    @Transactional
    public void eliminarPostre(Integer idPostre) {
        postreRepository.deleteById(idPostre);
    }
}