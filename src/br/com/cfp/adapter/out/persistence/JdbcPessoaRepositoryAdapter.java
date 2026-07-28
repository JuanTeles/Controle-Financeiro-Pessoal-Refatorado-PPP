package br.com.cfp.adapter.out.persistence;

import br.com.cfp.application.port.out.PessoaRepositoryPort;
import br.com.cfp.classes.Dao.ConexaoDAO;
import br.com.cfp.domain.Pessoa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class JdbcPessoaRepositoryAdapter implements PessoaRepositoryPort {

    @Override
    public void salvar(Pessoa pessoa) throws Exception {
        ConexaoDAO conex = new ConexaoDAO();
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = conex.getConnection();
            String sql = "insert into PESSOAS (CODIGO,NOME,CPF,RG,TELEFONE,PROFISSAO,EMAIL,GENERO,COD_USUARIO) values(?,?,?,?,?,?,?,?,?)";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, pessoa.getiCodPessoa());
            ps.setString(2, pessoa.getStrNome());
            ps.setString(3, pessoa.getStrCpf());
            ps.setInt(4, pessoa.getiRg());
            ps.setString(5, pessoa.getStrTelefone());
            ps.setString(6, pessoa.getStrProfissao());
            ps.setString(7, pessoa.getStrEmail());
            ps.setString(8, pessoa.getStrGenero());
            ps.setInt(9, pessoa.getiCodUsuario());
            ps.execute();
            conn.commit();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    throw new Exception("ERRO: " + e.getMessage());
                } catch (SQLException ex) {
                    throw new Exception("ERRO: " + ex.getMessage());
                }
            } else {
                throw new Exception("ERRO: " + e.getMessage());
            }
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    throw new Exception("ERRO: " + ex.getMessage());
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException ex) {
                    throw new Exception("ERRO: " + ex.getMessage());
                }
            }
        }
    }

    @Override
    public void atualizar(Pessoa pessoa) throws Exception {
        Connection conn = null;
        ConexaoDAO conex = new ConexaoDAO();
        PreparedStatement ps = null;
        try {
            conn = conex.getConnection();
            String sql = "update PESSOAS set CODIGO=?,NOME=?, CPF=?,RG=?,TELEFONE=?,PROFISSAO=?,EMAIL=?,GENERO=?  where CODIGO = " + pessoa.getiCodPessoa() + " AND COD_USUARIO = " + pessoa.getiCodUsuario();

            ps = conn.prepareStatement(sql);
            ps.setInt(1, pessoa.getiCodPessoa());
            ps.setString(2, pessoa.getStrNome());
            ps.setString(3, pessoa.getStrCpf());
            ps.setInt(4, pessoa.getiRg());
            ps.setString(5, pessoa.getStrTelefone());
            ps.setString(6, pessoa.getStrProfissao());
            ps.setString(7, pessoa.getStrEmail());
            ps.setString(8, pessoa.getStrGenero());
            ps.execute();
            conn.commit();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    throw new Exception("ERRO: " + e.getMessage());
                } catch (SQLException ex) {
                    throw new Exception("erro ao atualizar" + ex.getMessage());
                }
            } else {
                throw new Exception("erro ao atualizar" + e.getMessage());
            }
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    throw new Exception("erro " + ex.getMessage());
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException ex) {
                    throw new Exception("erro " + ex.getMessage());
                }
            }
        }
    }

    @Override
    public boolean verificaPessoa(int codPessoa, int codUsuario) throws Exception {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean resultado = false;

        try {
            conn = ConexaoDAO.getConnection();
            String sql = "select CODIGO from PESSOAS where CODIGO=? AND COD_USUARIO = ?";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, codPessoa);
            ps.setInt(2, codUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                resultado = true;
            }

        } catch (SQLException e) {
            throw new Exception("erro " + e.getMessage());
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    throw new Exception("erro " + ex.getMessage());
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException ex) {
                    throw new Exception("erro " + ex.getMessage());
                }
            }
        }
        return resultado;
    }

    @Override
    public void deletar(int codigo, int codUsuario) throws Exception {
        ConexaoDAO conex = new ConexaoDAO();
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = conex.getConnection();
            String sql = "delete from PESSOAS where CODIGO = ? and COD_USUARIO = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, codigo);
            ps.setInt(2, codUsuario);
            ps.execute();
            conn.commit();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    throw new Exception("Erro ao deletar a pessoa: " + e.getMessage());
                } catch (SQLException ex) {
                    throw new Exception("Erro ao deletar a pessoa: " + ex.getMessage());
                }
            } else {
                throw new Exception("ERRO: " + e.getMessage());
            }
        } finally {
            if (ps != null) {
                try { ps.close(); } catch (SQLException ex) { throw new Exception("ERRO: " + ex.getMessage()); }
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException ex) { throw new Exception("ERRO: " + ex.getMessage()); }
            }
        }
    }

    @Override
    public Optional<Pessoa> buscar(int codigo, int codUsuario) throws Exception {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexaoDAO.getConnection();
            String sql = "select CODIGO,NOME,CPF,RG,TELEFONE,PROFISSAO,EMAIL,GENERO,COD_USUARIO "
                    + "from PESSOAS where CODIGO=? AND COD_USUARIO = ?";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, codigo);
            ps.setInt(2, codUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Pessoa pessoa = new Pessoa();
                pessoa.setiCodPessoa(rs.getInt(1));
                pessoa.setStrNome(rs.getString(2));
                pessoa.setStrCpf(rs.getString(3));
                pessoa.setiRg(rs.getInt(4));
                pessoa.setStrTelefone(rs.getString(5));
                pessoa.setStrProfissao(rs.getString(6));
                pessoa.setStrEmail(rs.getString(7));
                pessoa.setStrGenero(rs.getString(8));
                pessoa.setiCodUsuario(rs.getInt(9));
                return Optional.of(pessoa);
            }
            return Optional.empty();

        } catch (SQLException e) {
            throw new Exception("erro " + e.getMessage());
        } finally {
            if (ps != null) {
                try { ps.close(); } catch (SQLException ex) { throw new Exception("erro " + ex.getMessage()); }
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException ex) { throw new Exception("erro " + ex.getMessage()); }
            }
        }
    }
}
