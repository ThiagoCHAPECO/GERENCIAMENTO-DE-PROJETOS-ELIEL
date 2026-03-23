package com.gerenciamento.projetos.repositories;

import com.gerenciamento.projetos.models.ProjetosModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<ProjetosModel, Long> {
}
