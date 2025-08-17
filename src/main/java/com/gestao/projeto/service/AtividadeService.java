package com.gestao.projeto.service;

import com.gestao.projeto.exception.AtividadeNotFoundException;
import com.gestao.projeto.model.Atividade;
import com.gestao.projeto.repository.AtividadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AtividadeService {

    @Autowired
    private AtividadeRepository atividadeRepository;

    public List<Atividade> listarTodas() {
        return atividadeRepository.findAll();
    }

    public Atividade buscarPorId(Long id) {
        return atividadeRepository.findById(id)
                .orElseThrow(() -> new AtividadeNotFoundException(id));
    }

    public Atividade criar(Atividade atividade) {
        return atividadeRepository.save(atividade);
    }

    public Atividade atualizar(Long id, Atividade atividadeAtualizada) {
        Atividade atividade = buscarPorId(id);
        
        atividade.setTitulo(atividadeAtualizada.getTitulo());
        atividade.setDescricao(atividadeAtualizada.getDescricao());
        atividade.setDataEntrega(atividadeAtualizada.getDataEntrega());
        atividade.setResponsavel(atividadeAtualizada.getResponsavel());
        atividade.setPrioridade(atividadeAtualizada.getPrioridade());
        atividade.setStatus(atividadeAtualizada.getStatus());
        
        return atividadeRepository.save(atividade);
    }

    public void deletar(Long id) {
        if (!atividadeRepository.existsById(id)) {
            throw new AtividadeNotFoundException(id);
        }
        atividadeRepository.deleteById(id);
    }

    public List<Atividade> buscarPorResponsavel(String responsavel) {
        return atividadeRepository.findByResponsavelContainingIgnoreCase(responsavel);
    }

    public List<Atividade> buscarPorStatus(Atividade.Status status) {
        return atividadeRepository.findByStatus(status);
    }

    public List<Atividade> buscarPorPrioridade(Atividade.Prioridade prioridade) {
        return atividadeRepository.findByPrioridade(prioridade);
    }

    public List<Atividade> buscarAtividadesVencidas() {
        return atividadeRepository.findAtividadesVencidas(LocalDateTime.now());
    }

    public List<Atividade> buscarAtividadesUrgentes() {
        return atividadeRepository.findAtividadesUrgentes();
    }

    public List<Atividade> buscarPorTitulo(String titulo) {
        return atividadeRepository.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Atividade> buscarPorPeriodo(LocalDateTime dataInicio, LocalDateTime dataFim) {
        return atividadeRepository.findByPeriodo(dataInicio, dataFim);
    }

    public Atividade alterarStatus(Long id, Atividade.Status novoStatus) {
        Atividade atividade = buscarPorId(id);
        atividade.setStatus(novoStatus);
        return atividadeRepository.save(atividade);
    }

    public Atividade alterarPrioridade(Long id, Atividade.Prioridade novaPrioridade) {
        Atividade atividade = buscarPorId(id);
        atividade.setPrioridade(novaPrioridade);
        return atividadeRepository.save(atividade);
    }
} 