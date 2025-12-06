package com.example.demoTrabalhoFinal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demoTrabalhoFinal.domain.Tarefa;
import com.example.demoTrabalhoFinal.repository.TarefaRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class TarefaService {
	@Autowired
	 private TarefaRepository tarefaRepository;
	 public TarefaService(TarefaRepository tarefaRepository) {
	    this.tarefaRepository = tarefaRepository;
	   }
	 @Transactional
	 public Tarefa salvar(Tarefa tarefa) {
		 return tarefaRepository.save(tarefa);
	 }
	 @Transactional(readOnly = true)
	 public Tarefa buscarPorId(Long id) {
		 return tarefaRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
	 }
	@Transactional(readOnly = true)
	 public List<Tarefa> listar() {
		 return tarefaRepository.findAll();
	 }
	 @Transactional
	 public void remover(Long id) {
		 tarefaRepository.deleteById(id);
	 }
	 @Transactional
	 public Tarefa editar(Long id,String nome, String responsavel) {
		 Tarefa tarefa = buscarPorId(id);
		 tarefa.setNome(nome);
		 tarefa.setResponsavel(responsavel);
		 return tarefa;
	 }
}
