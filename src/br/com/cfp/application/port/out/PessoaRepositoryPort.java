package br.com.cfp.application.port.out;

import br.com.cfp.domain.Pessoa;
import java.util.Optional;

public interface PessoaRepositoryPort {
    void salvar(Pessoa pessoa) throws Exception;
    void atualizar(Pessoa pessoa) throws Exception;
    void deletar(int codigo, int codUsuario) throws Exception;
    Optional<Pessoa> buscar(int codigo, int codUsuario) throws Exception;
    boolean verificaPessoa(int codPessoa, int codUsuario) throws Exception;
}
