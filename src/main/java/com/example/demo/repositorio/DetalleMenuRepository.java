package com.example.demo.repositorio;

import com.example.demo.entidad.DetalleMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleMenuRepository
        extends JpaRepository<DetalleMenu, Integer> {
}