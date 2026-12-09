package com.productsManager.productsManager.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;

import java.math.BigInteger;

@Entity
@Table(name = "Usuarios")

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(max = 100)
    private String nome;

    @Column(nullable = false)
    private BigInteger cpf;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    @Size(min = 8)
    private String senha;

    @Enumerated(EnumType.STRING)
    private Role role;

    public Role getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
