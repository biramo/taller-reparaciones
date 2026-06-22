package com.taller.tallerreparaciones.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Entity                               // 1. Le dice a Hibernate/JPA que esto es una tabla de la Base de Datos
@Table(name = "usuarios")             // 2. Forzamos a que la tabla en MySQL se llame "usuarios"
@Data                                 // 3. Lombok crea automáticamente los getters, setters y el toString()
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    // 4. Los Roles/Permisos del usuario
    @ElementCollection(fetch = FetchType.EAGER)//Guarda en otra tabla este valor
    @CollectionTable(name = "usuario_roles", joinColumns = @JoinColumn(name = "usuario_id"))
    @Column(name = "rol")
    private Set<String> roles;        // Un usuario puede tener varios roles. Ej: ["ROLE_ADMIN", "ROLE_MECANICO"]
}