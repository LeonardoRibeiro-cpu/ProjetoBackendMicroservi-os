package br.edu.iftm.tspi.pbackorm.cliente_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.iftm.tspi.pbackorm.cliente_service.domain.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, String> {

    List<Cliente> findByCidade(String cidade);
    List<Cliente> findByPais(String pais);
    List<Cliente> findByNomeContainingIgnoreCase(String nome);

   
}