package com.productsManager.productsManager.Repository;

import com.productsManager.productsManager.Entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;


//Repositório de produto//
public interface produtoRepository extends JpaRepository<Produto, Long> {



}
