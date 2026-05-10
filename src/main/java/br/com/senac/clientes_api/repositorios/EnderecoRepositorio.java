package br.com.senac.clientes_api.repositorios;

import br.com.senac.clientes_api.entidades.Enderecos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnderecoRepositorio extends JpaRepository <Enderecos, Long> {
    List<Enderecos> findByRuaContaining(String rua);
    List<Enderecos> findByCidade(String cidade);
    List<Enderecos> findByNumero(String numero);
}
