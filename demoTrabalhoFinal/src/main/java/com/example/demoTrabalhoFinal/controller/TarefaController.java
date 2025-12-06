package com.example.demoTrabalhoFinal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demoTrabalhoFinal.domain.Tarefa;
import com.example.demoTrabalhoFinal.service.TarefaService;



@RestController
@RequestMapping("/tarefas")
public class TarefaController{
	@Autowired
	  private TarefaService tarefaService;
	public TarefaController(TarefaService tarefaService) {
	    this.tarefaService = tarefaService;
	}

		
	@PostMapping(path="/criar")
	public ResponseEntity<Tarefa> create(@RequestBody Tarefa tarefa){
		Tarefa task = tarefaService.salvar(tarefa);
		return ResponseEntity.status(HttpStatus.CREATED).body(task);
	};
	@GetMapping("{id}")
	public ResponseEntity<Tarefa> getById(@PathVariable Long id){
		Tarefa task = tarefaService.buscarPorId(id);
		return ResponseEntity.ok(task);
	}
	@GetMapping()
	public ResponseEntity<List<Tarefa>> getAll(){
		List<Tarefa> tarefas = tarefaService.listar();
		return ResponseEntity.ok(tarefas);
	}
	@DeleteMapping(value = "delete")
	public ResponseEntity<String> delete(@RequestParam Long id){
		tarefaService.remover(id);
		return new ResponseEntity<String>("Tarefa deletada", HttpStatus.OK);
	}
	@PatchMapping("/editar/{id}")
	public ResponseEntity<Tarefa> editarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefa){
		Tarefa task = tarefaService.editar(id, tarefa.getNome(), tarefa.getResponsavel());
		return ResponseEntity.ok(task);
	}
}
