package com.taller.tallerreparaciones.repository;

import com.taller.tallerreparaciones.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);//Metodo para buscar usuario por username
    //Devuelve optional porque no sabemos si existe para que no pete el programa
}