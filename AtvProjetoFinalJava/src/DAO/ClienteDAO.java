package DAO;

import Model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteDAO {
    
    // CADASTRAR ANIMAL
    public void cadastrar(Cliente c) {

        String sql = "INSERT INTO cliente "
                + "(nome_cli, cpf_cli, tel_cli, email_cli, end_cli) "
                + "VALUES "
                + "(?, ?, ?, ?, ?)";

        try (Connection conn = DAO.Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCpf());
            stmt.setString(3, c.getTelefone());
            stmt.setString(4, c.getEmail());
            stmt.setString(5, c.getEndereco());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EDITAR ANIMAL
    public void editar(Cliente c) {

        String sql = "UPDATE cliente SET "
                + "nome_cli=?, "
                + "cpf_cli=?, "
                + "tel_cli=?, "
                + "email_cli=?, "
                + "end_cli=? "
                + "WHERE id_cli=?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCpf());
            stmt.setString(3, c.getTelefone());
            stmt.setString(4, c.getEmail());
            stmt.setString(5, c.getEndereco());
            stmt.setInt(6, c.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EXCLUIR ANIMAL
    public void excluir(int id) {

        String sql = "DELETE FROM cliente WHERE id_cli = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CONSULTAR ANIMAL
    public Cliente consultar(int id) {

        String sql = "SELECT * FROM cliente WHERE id_cli = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Cliente c = new Cliente();

                c.setId(rs.getInt("id_cli"));
                c.setNome(rs.getString("nome_cli"));
                c.setCpf(rs.getString("cpf_cli"));
                c.setTelefone(rs.getString("tel_cli"));
                c.setEmail(rs.getString("email_cli"));
                c.setEndereco(rs.getString("end_cli"));

                return c;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR ANIMAIS
    public ArrayList<Cliente> listar() {

        ArrayList<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Cliente c = new Cliente();

                c.setId(rs.getInt("id_cli"));
                c.setNome(rs.getString("nome_cli"));
                c.setCpf(rs.getString("cpf_cli"));
                c.setTelefone(rs.getString("tel_cli"));
                c.setEmail(rs.getString("email_cli"));
                c.setEndereco(rs.getString("end_cli"));

                clientes.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clientes;
    }
}
