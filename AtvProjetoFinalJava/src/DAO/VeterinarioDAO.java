package DAO;

import Model.Veterinario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class VeterinarioDAO {
    
    // CADASTRAR ANIMAL
    public void cadastrar(Veterinario v) {

        String sql = "INSERT INTO veterinario "
                + "(nome_vet, tel_vet, "
                + "email_vet, espe_vet, "
                + "crmv_vet) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, v.getNome());
            stmt.setString(2, v.getTelefone());
            stmt.setString(3, v.getEmail());
            stmt.setString(4, v.getEspe());
            stmt.setString(5, v.getCrmv());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EDITAR ANIMAL
    public void editar(Veterinario v) {

        String sql = "UPDATE veterinairo SET "
                + "nome_vet = ?, tel_vet = ?, "
                + "email_vet = ?, espe_vet = ?, "
                + "crmv_vet = ?"
                + "WHERE id_vet = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, v.getNome());
            stmt.setString(2, v.getTelefone());
            stmt.setString(3, v.getEmail());
            stmt.setString(4, v.getEspe());
            stmt.setString(5, v.getCrmv());
            stmt.setInt(6, v.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EXCLUIR ANIMAL
    public void excluir(int id) {

        String sql = "DELETE FROM veterinario WHERE id_vet = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CONSULTAR ANIMAL
    public Veterinario consultar(int id) {

        String sql = "SELECT * FROM veterinario WHERE id_vet = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Veterinario v = new Veterinario();

                v.setId(rs.getInt("id_vet"));
                v.setNome(rs.getString("nome_vet"));
                v.setTelefone(rs.getString("tel_vet"));
                v.setEmail(rs.getString("email_vet"));
                v.setEspe(rs.getString("espe_vet"));
                v.setCrmv(rs.getString("crmv_vet"));

                return v;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR ANIMAIS
    public ArrayList<Veterinario> listar() {

        ArrayList<Veterinario> veterinarios = new ArrayList<>();

        String sql = "SELECT * FROM veterinario";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Veterinario v = new Veterinario();

                v.setId(rs.getInt("id_vet"));
                v.setNome(rs.getString("nome_vet"));
                v.setTelefone(rs.getString("tel_vet"));
                v.setEmail(rs.getString("email_vet"));
                v.setEspe(rs.getString("espe_vet"));
                v.setCrmv(rs.getString("crmv_vet"));

                veterinarios.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return veterinarios;
    }
}
