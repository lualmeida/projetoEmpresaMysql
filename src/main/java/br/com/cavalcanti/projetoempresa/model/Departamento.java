package br.com.cavalcanti.projetoempresa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //para indicar que a classe corresponde a uma entidade armazenável
@Table(name="departamento") //para identificar a tabela no bd
public class Departamento {
	
	@Id //informa que o atributo é chave primária
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@Column(name="nome",length = 50, nullable = false)
	private String nome;
	
	@Column(name = "andar", nullable = false)
	private int andar;
	
	@Column(name = "chefe", nullable = true)
	private String chefe;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getAndar() {
		return andar;
	}
	public void setAndar(int andar) {
		this.andar = andar;
	}
	public Departamento() {
		super();
	}

	
}
