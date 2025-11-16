package com.example.hermit.afa_profucciones.repository;

import com.example.hermit.afa_profucciones.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // con esto ya tienes save(), findAll(), findById(), etc.
}
