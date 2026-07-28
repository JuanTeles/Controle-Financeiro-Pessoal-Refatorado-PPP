package br.com.cfp.adapter.in.swing;

import br.com.cfp.application.usecase.BuscarPessoaUseCase;
import br.com.cfp.application.usecase.CadastrarPessoaUseCase;
import br.com.cfp.application.usecase.ExcluirPessoaUseCase;
import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clLog;
import br.com.cfp.domain.Pessoa;
import br.com.cfp.views.CadastroPessoa;

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Optional;

public class CadastroPessoaController implements ActionListener {

    private final CadastroPessoa cadastroPessoa;
    private final CadastrarPessoaUseCase cadastrarPessoaUseCase;
    private final ExcluirPessoaUseCase excluirPessoaUseCase;
    private final BuscarPessoaUseCase buscarPessoaUseCase;

    private Pessoa pessoa;

    public CadastroPessoaController(CadastroPessoa cadastroPessoa,
                                     CadastrarPessoaUseCase cadastrarPessoaUseCase,
                                     ExcluirPessoaUseCase excluirPessoaUseCase,
                                     BuscarPessoaUseCase buscarPessoaUseCase) {
        this.cadastroPessoa = cadastroPessoa;
        this.cadastrarPessoaUseCase = cadastrarPessoaUseCase;
        this.excluirPessoaUseCase = excluirPessoaUseCase;
        this.buscarPessoaUseCase = buscarPessoaUseCase;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if ("cadastrar".equals(e.getActionCommand())) {
            try {
                this.pessoa = this.cadastroPessoa.getPessoa();
                cadastrarPessoaUseCase.executar(this.pessoa);

                JOptionPane.showMessageDialog(null, "Cadastro realizado/atualizado com sucesso", "CFP - Informa", JOptionPane.INFORMATION_MESSAGE);
                new clLog("Cadastro realizado/atualizado com sucesso");
            } catch (Exception mensagem) {
                mostrarErro(mensagem);
            }
        }

        if ("excluir".equals(e.getActionCommand())) {
            if (this.pessoa != null) {
                try {
                    excluirPessoaUseCase.executar(this.pessoa.getiCodPessoa(), this.cadastroPessoa.getiCodUsuario());
                    this.pessoa = this.cadastroPessoa.apagarPessoa(this.pessoa);
                    JOptionPane.showMessageDialog(null, "Cadastro apagado com sucesso", "CFP - Informa", JOptionPane.INFORMATION_MESSAGE);
                    new clLog("Cadastro apagado com sucesso");
                } catch (Exception mensagem) {
                    mostrarErro(mensagem);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Não possuem dados para apagar", "CFP - Informa", JOptionPane.INFORMATION_MESSAGE);
                new clLog("Tentativa de apagar pessoa, porem não possui dados para apagar");
            }
        }

        if ("cancelar".equals(e.getActionCommand())) {
            new clLog("Saindo do Cadastro de Pessoa");
            this.cadastroPessoa.dispose();
        }

        if ("limpar".equals(e.getActionCommand())) {
            this.pessoa = this.cadastroPessoa.limparCampos();
            new clLog("Limpado Campos do Cadastro de Pessoas");
        }

        if ("pesquisar".equals(e.getActionCommand())) {
            try {
                Optional<Pessoa> encontrada = buscarPessoaUseCase.executar(
                        cadastroPessoa.getCodPessoa(), cadastroPessoa.getiCodUsuario());

                if (encontrada.isPresent()) {
                    this.pessoa = encontrada.get();
                    cadastroPessoa.setPessoa(this.pessoa);
                    JOptionPane.showMessageDialog(null, "Pessoa encontrada", "CFP - Informa", JOptionPane.INFORMATION_MESSAGE);
                    new clLog("Pessoa encontrada no banco de dados");
                } else {
                    JOptionPane.showMessageDialog(null, "Pessoa não encontrada", "CFP - Informa", JOptionPane.WARNING_MESSAGE);
                    new clLog("Pessoa não encontrada no banco de dados");
                }
            } catch (Exception mensagem) {
                new clLog("Erro na busca da pessoa: " + mensagem.getMessage());
                mostrarErro(mensagem);
            }
        }
    }

    private void mostrarErro(Exception mensagem) {
        String erro = mensagem.getMessage() != null ? mensagem.getMessage() : mensagem.toString();
        JOptionPane.showMessageDialog(null, erro.replace("br.com.cfp.classes.clExceptions: ", ""), "CFP - Informa", JOptionPane.WARNING_MESSAGE);
    }
}
