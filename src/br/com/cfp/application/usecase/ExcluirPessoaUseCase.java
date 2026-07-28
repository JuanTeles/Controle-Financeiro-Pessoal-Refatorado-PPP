package br.com.cfp.application.usecase;

import br.com.cfp.application.port.out.PessoaRepositoryPort;

public class ExcluirPessoaUseCase {

    private final PessoaRepositoryPort repository;

    public ExcluirPessoaUseCase(PessoaRepositoryPort repository) {
        this.repository = repository;
    }

    public void executar(int codigo, int codUsuario) throws Exception {
        repository.deletar(codigo, codUsuario);
    }
}
