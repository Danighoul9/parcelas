package com.daw.parcelas.repository;

import com.daw.parcelas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /** La usa el UserDetailsService para buscar al usuario que intenta entrar. */
    Optional<Usuario> findByUsername(String username);

    boolean existsByUsername(String username);

}