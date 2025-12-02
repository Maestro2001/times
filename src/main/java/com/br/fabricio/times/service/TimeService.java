package com.br.fabricio.times.service;

import com.br.fabricio.times.exeptions.ResourceNotFoundException;
import com.br.fabricio.times.model.TimeModel;
import com.br.fabricio.times.repository.TimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TimeService {

    @Autowired
    private TimeRepository timeRepository;

    public TimeModel save(TimeModel time) {
        return timeRepository.save(time);
    }

    public List<TimeModel> findAll() {
        return timeRepository.findAll();
    }

    public TimeModel findById(Long id) {
        return timeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Time não encontrado com ID: " + id)
        );
    }

    public void delete(Long id) {
        TimeModel time = findById(id); // Verifica se existe antes de excluir
        timeRepository.delete(time);
    }
}