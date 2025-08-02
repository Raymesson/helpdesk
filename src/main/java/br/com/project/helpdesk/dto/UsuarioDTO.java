package br.com.project.helpdesk.dto;

import org.springframework.beans.BeanUtils;

import br.com.project.helpdesk.entity.UsuarioEntity;

public class UsuarioDTO {

	private Long id;
	private String nome;
	private String senha;
	
	public UsuarioDTO(UsuarioEntity usuario) {
		BeanUtils.copyProperties(usuario, this);
		
		/* esse comando é o mesmo que fazer 
		 * this.nome = usuario.getNome();
    	   this.senha = usuario.getsenha();*/
	}
	
	public UsuarioDTO(){
		//importante ter um construtor vazio, springboot exige em algumas situações
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	
	
}
