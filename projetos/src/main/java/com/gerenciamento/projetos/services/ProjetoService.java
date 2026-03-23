package com.gerenciamento.projetos.services;

import com.gerenciamento.projetos.repositories.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gerenciamento.projetos.models.ProjetosModel;
import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {
    @Autowired
    private ProjetoRepository projetoRepository;

    public List<ProjetosModel> findAll(){
        return projetoRepository.findAll();
    }

    public Optional<ProjetosModel> findById(Long id){
        return projetoRepository.findById(id);
    }

    public void delete(Long id){
        projetoRepository.deleteById(id);
    }

    public ProjetosModel save(ProjetosModel projetosModel){
        return projetoRepository.save(projetosModel);
    }
}
