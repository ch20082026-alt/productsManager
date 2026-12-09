package com.productsManager.productsManager.Service;


import com.productsManager.productsManager.Entity.Produto;
import org.springframework.stereotype.Service;
import com.productsManager.productsManager.Repository.produtoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class serviceProduto {
    private final produtoRepository repository;


    public serviceProduto(produtoRepository repository) {
        this.repository = repository;
    }

    public Produto addProduto(Produto p){
        return repository.save(p);
    }
    public void excProduto(Produto p){
        repository.delete(p);
    }
    public List<Produto> listarProduto(){
        return repository.findAll();

    }
    public Optional<Produto> pesquisarPorId(Long id){
        return repository.findById(id);
    }

    public void excluirPorId(Long id) {
        repository.deleteById(id);
    }

}
