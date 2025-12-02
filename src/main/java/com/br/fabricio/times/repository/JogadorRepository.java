package com.br.fabricio.times.repository;

import com.br.fabricio.times.model.JogadorModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JogadorRepository extends JpaRepository<JogadorModel, Long> {

    Page<JogadorModel> findAll(Pageable pageable);

    Page<JogadorModel> findByNomeContainsIgnoreCase(String nome, Pageable pageable);
}
