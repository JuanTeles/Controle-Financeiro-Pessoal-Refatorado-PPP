package br.com.cfp.application.port.out;

import br.com.cfp.domain.Pessoa;

public interface PessoaRepositoryPort {
    void salvar(Pessoa pessoa) throws Exception;
    void atualizar(Pessoa pessoa) throws Exception;
    boolean verificaPessoa(int codPessoa, int codUsuario) throws Exception;
}
