package com.br.fabricio.times.service;

import com.br.fabricio.times.dto.JogadorDTO;
import com.br.fabricio.times.exeptions.ResourceNotFoundException;
import com.br.fabricio.times.model.JogadorModel;
import com.br.fabricio.times.model.TimeModel;
import com.br.fabricio.times.repository.JogadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class JogadorService {

    @Autowired
    private JogadorRepository jogadorRepository;

    @Autowired
    private TimeService timeService;


    public JogadorModel findById(Long id) {
        return jogadorRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Jogador não encontrado com ID: " + id)
        );
    }

    public Page<JogadorModel> findPaginatedAndSearch(String search, Pageable pageable) {
        if (search.isBlank()) {
            return jogadorRepository.findAll(pageable);
        } else {
            return jogadorRepository.findByNomeContainsIgnoreCase(search, pageable);
        }
    }

    public JogadorModel save(JogadorModel jogador) {
        return jogadorRepository.save(jogador);
    }


    public JogadorModel saveFromDTO(JogadorDTO dto) {
        TimeModel time = timeService.findById(dto.getTimeId());

        JogadorModel jogador = new JogadorModel();
        jogador.setNome(dto.getNome());
        jogador.setPosicao(dto.getPosicao());
        jogador.setNumeroCamisa(dto.getNumeroCamisa());
        jogador.setTime(time);

        return jogadorRepository.save(jogador);
    }


    public void delete(Long id) {
        JogadorModel jogador = findById(id);
        jogadorRepository.delete(jogador);
    }
}