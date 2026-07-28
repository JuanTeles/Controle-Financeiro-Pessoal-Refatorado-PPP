package br.com.cfp.application.usecase;

import br.com.cfp.application.port.out.PessoaRepositoryPort;
import br.com.cfp.domain.Pessoa;
import java.util.Optional;

public class BuscarPessoaUseCase {

    private final PessoaRepositoryPort repository;

    public BuscarPessoaUseCase(PessoaRepositoryPort repository) {
        this.repository = repository;
    }

    public Optional<Pessoa> executar(int codigo, int codUsuario) throws Exception {
        return repository.buscar(codigo, codUsuario);
    }
}
