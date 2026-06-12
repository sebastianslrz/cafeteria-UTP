package com.example.demo.repositorio;

import com.example.demo.entidad.Resena;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResenaRepository
        extends JpaRepository<Resena, Integer> {
}