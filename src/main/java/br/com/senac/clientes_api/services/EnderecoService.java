package br.com.senac.clientes_api.services;

import br.com.senac.clientes_api.dtos.EnderecoFiltroDto;
import br.com.senac.clientes_api.dtos.EnderecoRequestDto;
import br.com.senac.clientes_api.entidades.Enderecos;
import br.com.senac.clientes_api.repositorios.EnderecoRepositorio;

import java.util.List;
import java.util.Optional;

public class EnderecoService {

    private EnderecoRepositorio enderecoRepositorio;

    public EnderecoService(EnderecoRepositorio enderecoRepositorio) {
        this.enderecoRepositorio = enderecoRepositorio;
    }

    public List<Enderecos> listar (EnderecoFiltroDto filtro){
        if(filtro.getRua() != null) {
         return enderecoRepositorio.findByRuaContaining(filtro.getRua());
      }
        if(filtro.getCidade() != null) {
            return enderecoRepositorio.findByCidade(filtro.getCidade());
        }
        if(filtro.getNumero() != null) {
            return enderecoRepositorio.findByNumero(filtro.getNumero());
        }
        return enderecoRepositorio.findAll();
    }

    public Enderecos criar(EnderecoRequestDto endereco) {
        Enderecos enderecoPersist = this.enderecosRequestDtoParaEnderecos(endereco);

        return enderecoRepositorio.save(enderecoPersist);
    }

    public Enderecos atualizar(Long id, EnderecoRequestDto endereco) {
        if(enderecoRepositorio.existsById(id)){
            Enderecos enderecoPersist = this.enderecosRequestDtoParaEnderecos(endereco);
            enderecoPersist.setId(id);

            return enderecoRepositorio.save(enderecoPersist);
        }

        throw new RuntimeException("Endereço não encontrado");
    }

    public void deletar(Long id) {
        if(enderecoRepositorio.existsById(id)) {
            enderecoRepositorio.deleteById(id);
        }

        throw new RuntimeException("Endereco não encontrado");
    }

    public Enderecos listarPorId(Long id) {
        Optional<Enderecos> retorno = enderecoRepositorio.findById(id);
        if(retorno.isPresent()) {
            return retorno.get();
        }

        throw new RuntimeException("Endereço não encontrado");
    }

    private Enderecos enderecosRequestDtoParaEnderecos(EnderecoRequestDto entrada) {
        Enderecos saida = new Enderecos();
        saida.setRua(entrada.getRua());
        saida.setBairro(entrada.getBairro());
        saida.setCidade(entrada.getCidade());
        saida.setComplemento(entrada.getComplemento());
        saida.setCep(entrada.getCep());
        saida.setEstado(entrada.getEstado());

        return saida;
    }
}







