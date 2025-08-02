package br.com.project.helpdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.project.helpdesk.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

}
