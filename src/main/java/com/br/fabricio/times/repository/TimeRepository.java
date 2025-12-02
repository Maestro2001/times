package com.br.fabricio.times.repository;

import com.br.fabricio.times.model.TimeModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TimeRepository extends JpaRepository<TimeModel, Long> {

}
