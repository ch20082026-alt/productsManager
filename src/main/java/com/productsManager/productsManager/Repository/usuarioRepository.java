package com.productsManager.productsManager.Repository;

import com.productsManager.productsManager.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.List;


//Repositório de usuários//
public interface usuarioRepository extends JpaRepository<Usuario, Long> {

    Usuario findByEmail(String email);
}
