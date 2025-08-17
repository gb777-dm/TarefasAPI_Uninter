package com.gestao.projeto.controller;

import com.gestao.projeto.model.Atividade;
import com.gestao.projeto.service.AtividadeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/atividades")
@CrossOrigin(origins = "*")
public class AtividadeController {

	@Autowired
	private AtividadeService atividadeService;

	@PostMapping
	public ResponseEntity<Atividade> criar(@Valid @RequestBody Atividade atividade) {
		Atividade novaAtividade = atividadeService.criar(atividade);
		return ResponseEntity.status(HttpStatus.CREATED).body(novaAtividade);
	}

	@GetMapping
	public ResponseEntity<List<Atividade>> listarTodas() {
		List<Atividade> atividades = atividadeService.listarTodas();
		return ResponseEntity.ok(atividades);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Atividade> buscarPorId(@PathVariable Long id) {
		Atividade atividade = atividadeService.buscarPorId(id);
		return ResponseEntity.ok(atividade);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Atividade> atualizar(
			@PathVariable Long id,
			@Valid @RequestBody Atividade atividade) {
		Atividade atividadeAtualizada = atividadeService.atualizar(id, atividade);
		return ResponseEntity.ok(atividadeAtualizada);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		atividadeService.deletar(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/responsavel/{responsavel}")
	public ResponseEntity<List<Atividade>> buscarPorResponsavel(@PathVariable String responsavel) {
		List<Atividade> atividades = atividadeService.buscarPorResponsavel(responsavel);
		return ResponseEntity.ok(atividades);
	}

	@GetMapping("/status/{status}")
	public ResponseEntity<List<Atividade>> buscarPorStatus(@PathVariable Atividade.Status status) {
		List<Atividade> atividades = atividadeService.buscarPorStatus(status);
		return ResponseEntity.ok(atividades);
	}

	@GetMapping("/prioridade/{prioridade}")
	public ResponseEntity<List<Atividade>> buscarPorPrioridade(@PathVariable Atividade.Prioridade prioridade) {
		List<Atividade> atividades = atividadeService.buscarPorPrioridade(prioridade);
		return ResponseEntity.ok(atividades);
	}

	@GetMapping("/vencidas")
	public ResponseEntity<List<Atividade>> buscarAtividadesVencidas() {
		List<Atividade> atividades = atividadeService.buscarAtividadesVencidas();
		return ResponseEntity.ok(atividades);
	}

	@GetMapping("/urgentes")
	public ResponseEntity<List<Atividade>> buscarAtividadesUrgentes() {
		List<Atividade> atividades = atividadeService.buscarAtividadesUrgentes();
		return ResponseEntity.ok(atividades);
	}

	@GetMapping("/busca")
	public ResponseEntity<List<Atividade>> buscarPorTitulo(@RequestParam String titulo) {
		List<Atividade> atividades = atividadeService.buscarPorTitulo(titulo);
		return ResponseEntity.ok(atividades);
	}

	@GetMapping("/periodo")
	public ResponseEntity<List<Atividade>> buscarPorPeriodo(
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFim) {
		List<Atividade> atividades = atividadeService.buscarPorPeriodo(dataInicio, dataFim);
		return ResponseEntity.ok(atividades);
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<Atividade> alterarStatus(
			@PathVariable Long id,
			@RequestParam Atividade.Status status) {
		Atividade atividade = atividadeService.alterarStatus(id, status);
		return ResponseEntity.ok(atividade);
	}

	@PatchMapping("/{id}/prioridade")
	public ResponseEntity<Atividade> alterarPrioridade(
			@PathVariable Long id,
			@RequestParam Atividade.Prioridade prioridade) {
		Atividade atividade = atividadeService.alterarPrioridade(id, prioridade);
		return ResponseEntity.ok(atividade);
	}
} 