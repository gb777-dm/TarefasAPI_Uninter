package com.gestao.projeto.repository;

import com.gestao.projeto.model.Atividade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AtividadeRepository extends JpaRepository<Atividade, Long> {
    
    // Buscar por responsável
    List<Atividade> findByResponsavelContainingIgnoreCase(String responsavel);
    
    // Buscar por status
    List<Atividade> findByStatus(Atividade.Status status);
    
    // Buscar por prioridade
    List<Atividade> findByPrioridade(Atividade.Prioridade prioridade);
    
    // Buscar atividades vencidas
    @Query("SELECT a FROM Atividade a WHERE a.dataEntrega < :dataAtual AND a.status != 'CONCLUIDA'")
    List<Atividade> findAtividadesVencidas(@Param("dataAtual") LocalDateTime dataAtual);
    
    // Buscar atividades por período
    @Query("SELECT a FROM Atividade a WHERE a.dataEntrega BETWEEN :dataInicio AND :dataFim")
    List<Atividade> findByPeriodo(@Param("dataInicio") LocalDateTime dataInicio, 
                                  @Param("dataFim") LocalDateTime dataFim);
    
    // Buscar por título contendo texto
    List<Atividade> findByTituloContainingIgnoreCase(String titulo);
    
    // Buscar atividades urgentes
    @Query("SELECT a FROM Atividade a WHERE a.prioridade = 'URGENTE' AND a.status != 'CONCLUIDA'")
    List<Atividade> findAtividadesUrgentes();
} 