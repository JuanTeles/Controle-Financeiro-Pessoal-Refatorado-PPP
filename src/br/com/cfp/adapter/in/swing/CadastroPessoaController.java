package br.com.cfp.adapter.in.swing;

import br.com.cfp.application.usecase.CadastrarPessoaUseCase;
import br.com.cfp.classes.Dao.PessoaDAO;
import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clLog;
import br.com.cfp.domain.Pessoa;
import br.com.cfp.views.CadastroPessoa;

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CadastroPessoaController implements ActionListener {

    private final CadastroPessoa cadastroPessoa;
    private final CadastrarPessoaUseCase cadastrarPessoaUseCase;
    
    // DAO antigo mantido apenas para os casos de uso não refatorados (pesquisar, excluir)
    private PessoaDAO pessoaDao = new PessoaDAO();
    private Pessoa pessoa;

    public CadastroPessoaController(CadastroPessoa cadastroPessoa, CadastrarPessoaUseCase cadastrarPessoaUseCase) {
        this.cadastroPessoa = cadastroPessoa;
        this.cadastrarPessoaUseCase = cadastrarPessoaUseCase;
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
                String erro = mensagem.getMessage() != null ? mensagem.getMessage() : mensagem.toString();
                JOptionPane.showMessageDialog(null, erro.replace("br.com.cfp.classes.clExceptions: ", ""), "CFP - Informa", JOptionPane.WARNING_MESSAGE);
            }
        }

        if ("excluir".equals(e.getActionCommand())) {
            if (this.pessoa != null) {
                try {
                    pessoaDao.delete(this.pessoa.getiCodPessoa(), this.cadastroPessoa.getiCodUsuario());
                    this.pessoa = this.cadastroPessoa.apagarPessoa(this.pessoa);
                    JOptionPane.showMessageDialog(null, "Cadastro apagado com sucesso", "CFP - Informa", JOptionPane.INFORMATION_MESSAGE);
                    new clLog("Cadastro apagado Apagada");
                } catch (clExceptions mensagem) {
                    String erro = mensagem.getMessage() != null ? mensagem.getMessage() : mensagem.toString();
                    JOptionPane.showMessageDialog(null, erro.replace("br.com.cfp.classes.clExceptions: ", ""), "CFP - Informa", JOptionPane.WARNING_MESSAGE);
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
                // Aqui o PessoaDAO ainda retorna clPessoa no método antigo.
                // Mas precisaremos alterar isso porque a view agora espera domain.Pessoa
                // Precisamos atualizar o PessoaDAO antigo ou criar um mapeamento rápido.
                // Como atualizaremos o CadastroPessoa para usar domain.Pessoa, 
                // chamaremos o getPessoa adaptado.
                br.com.cfp.classes.clPessoa oldPessoa = pessoaDao.getPessoa(cadastroPessoa.getCodPessoa(), cadastroPessoa.getiCodUsuario());
                if (oldPessoa != null) {
                    this.pessoa = new Pessoa();
                    this.pessoa.setiCodPessoa(oldPessoa.getiCodPessoa());
                    this.pessoa.setStrNome(oldPessoa.getStrNome());
                    this.pessoa.setStrCpf(oldPessoa.getStrCpf());
                    this.pessoa.setiRg(oldPessoa.getiRg());
                    this.pessoa.setStrTelefone(oldPessoa.getStrTelefone());
                    this.pessoa.setStrProfissao(oldPessoa.getStrProfissao());
                    this.pessoa.setStrEmail(oldPessoa.getStrEmail());
                    this.pessoa.setStrGenero(oldPessoa.getStrGenero());
                    this.pessoa.setiCodUsuario(oldPessoa.getiCodUsuario());
                    
                    cadastroPessoa.setPessoa(this.pessoa);
                    JOptionPane.showMessageDialog(null, "Pessoa encontrada", "CFP - Informa", JOptionPane.INFORMATION_MESSAGE);
                    new clLog("Pessoa encontrada no banco de dados");
                }
            } catch (clExceptions mensagem) {
                String erro = mensagem.getMessage() != null ? mensagem.getMessage() : mensagem.toString();
                new clLog("Erro na busca da pessoa: " + erro);
                JOptionPane.showMessageDialog(null, erro.replace("br.com.cfp.classes.clExceptions: ", ""), "CFP - Informa", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
