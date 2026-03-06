package com.example.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Rol;
import com.example.model.RolNombre;

public interface RolRepository extends JpaRepository<Rol, Integer>{

    Optional<Rol> findByNombre(RolNombre nombre);

}