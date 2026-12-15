package com.daw.parcelas.security;

import com.daw.parcelas.model.Usuario;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Locale;

/**
 * Lo que Spring Security guarda en el SecurityContext (y, por tanto, en la sesión HTTP)
 * cuando el usuario se autentica.
 *
 * Usamos una clase propia en lugar de org.springframework.security.core.userdetails.User
 * para llevar también el id y el nombre del usuario:
 *  - el id permite filtrar "mis inmersiones" sin volver a buscar al usuario por username;
 *  - el nombre se muestra en la cabecera de todas las páginas con sec:authentication.
 *
 * No guardamos aquí la entidad Usuario: es un objeto JPA con relaciones perezosas
 * y no debe vivir en la sesión.
 */
public class UsuarioPrincipal implements UserDetails, CredentialsContainer {

    private final Long id;
    private final String username;
    private String password;   // no final: se borra tras autenticar
    private final String nombre;
    private final String rol;

    public UsuarioPrincipal(Usuario usuario) {
        this.id = usuario.getId();
        this.username = usuario.getUsername();
        this.password = usuario.getPassword();
        this.nombre = usuario.getNombre();
        this.rol = usuario.getRol().name();
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
    public String getIniciales() {
        String[] palabras = nombre == null ? new String[0] : nombre.trim().split("\\s+");
        if (palabras.length == 0 || palabras[0].isBlank()) {
            return "";
        }
        String primera = palabras[0].substring(0, 1);
        String ultima = palabras.length > 1
                ? palabras[palabras.length - 1].substring(0, 1)
                : "";
        return (primera + ultima).toUpperCase(Locale.ROOT);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + rol));
    }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getUsername() { return username; }

    /**
     * Spring Security llama a este método justo después de un login correcto:
     * así el hash de la contraseña no se queda guardado en la sesión.
     */
    @Override
    public void eraseCredentials() {
        this.password = null;
    }

    // isAccountNonExpired(), isAccountNonLocked(), isCredentialsNonExpired() e isEnabled()
    // tienen implementación por defecto (true) en la interfaz UserDetails.
}