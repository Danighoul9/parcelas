package com.daw.parcelas.config;

import com.daw.parcelas.model.Rol;
import com.daw.parcelas.model.Usuario;
import com.daw.parcelas.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class UsuariosIniciales implements CommandLineRunner {
    private String claveAdmin;
    private UsuarioRepository repositorio;
    private PasswordEncoder codificador;

    public UsuariosIniciales(UsuarioRepository repositorio, PasswordEncoder codificador) {
        this.repositorio = repositorio;
        this.codificador = codificador;
    }

    @Override public void run(String... args) {
        repositorio.findByUsername("admin")
                .orElseGet(() -> {
                    var admin = new Usuario("admin", codificador.encode("12345678"), "Administrador", Rol.ADMIN);
                    return repositorio.save(admin);
                });
        ;
    }
}