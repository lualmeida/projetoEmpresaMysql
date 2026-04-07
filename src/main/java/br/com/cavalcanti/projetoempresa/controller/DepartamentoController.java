package br.com.cavalcanti.projetoempresa.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cavalcanti.projetoempresa.dao.DepartamentoDAO;
import br.com.cavalcanti.projetoempresa.model.Departamento;

@RestController
public class DepartamentoController {
	
	@Autowired
	private DepartamentoDAO dao;
	
	@GetMapping("departamento")
	public ArrayList<Departamento> recuperarTodos(){
		ArrayList<Departamento> lista;
		lista = (ArrayList<Departamento>)dao.findAll();
		return lista;
		
	}

	public DepartamentoDAO getDao() {
		return dao;
	}

	public void setDao(DepartamentoDAO dao) {
		this.dao = dao;
	}
}
