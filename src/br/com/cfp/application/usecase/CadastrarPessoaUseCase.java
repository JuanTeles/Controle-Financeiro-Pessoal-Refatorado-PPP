package br.com.cfp.application.usecase;

import br.com.cfp.application.port.out.PessoaRepositoryPort;
import br.com.cfp.domain.Pessoa;

public class CadastrarPessoaUseCase {

    private final PessoaRepositoryPort repository;

    public CadastrarPessoaUseCase(PessoaRepositoryPort repository) {
        this.repository = repository;
    }

    public void executar(Pessoa pessoa) throws Exception {
        if (repository.verificaPessoa(pessoa.getiCodPessoa(), pessoa.getiCodUsuario())) {
            repository.atualizar(pessoa);
        } else {
            // Pode haver regras de negócio adicionais aqui futuramente
            repository.salvar(pessoa);
        }
    }
}
