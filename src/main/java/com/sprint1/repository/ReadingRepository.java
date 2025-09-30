package com.sprint1.repository;

import com.sprint1.model.Reading;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReadingRepository extends JpaRepository<Reading, Long> {

    List<Reading> findBySensorId(String sensorId);
    // Aqui você pode adicionar métodos customizados, se precisar
    // Exemplo: List<Reading> findBySensorId(Long sensorId);
}
