package DAO;

import Model.Consulta;
import Model.Animal;
import Model.Cliente;
import Model.Veterinario;
import DAO.AnimalDAO;
import DAO.ClienteDAO;
import DAO.VeterinarioDAO;

import java.sql.*;
import java.util.ArrayList;


public class ConsultaDAO {



    // CADASTRAR ANIMAL
    public void cadastrar(Consulta c) {

        String sql = "INSERT INTO consultas "
                + "(id_cli, id_ani, desc_cons) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, c.getCliente().getId());
            stmt.setInt(2, c.getAnimal().getId());
            stmt.setString(3, c.getDescricao());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EDITAR CONSULTA
    public void editar(Consulta c) {

        String sql = "UPDATE consultas SET "
                + "id_vet = ?, "
                + "diag_cons = ?, "
                + "valor_cons = ?, "
                + "status_cons = ? "
                + "WHERE id_cons = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, c.getVeterinario().getId());
            stmt.setString(2, c.getDiagnostico());
            stmt.setDouble(3, c.getValor());
            stmt.setString(4, c.getStatus());
            stmt.setInt(5, c.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EXCLUIR ANIMAL
    public void excluir(int id) {

        String sql = "DELETE FROM consultas WHERE id_cons = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CONSULTAR ANIMAL
    public Consulta consultar(int id) {

        String sql = "SELECT * FROM consultas WHERE id_cons = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Consulta c = new Consulta();

                c.setId(rs.getInt("id_cons"));
                
                ClienteDAO cldao = new ClienteDAO();
                Cliente cl = cldao.consultar(rs.getInt("id_cli"));
                c.setCliente(cl);
                
                AnimalDAO adao = new AnimalDAO();
                Animal a = adao.consultar(rs.getInt("id_ani"));
                c.setAnimal(a);
                
                VeterinarioDAO vdao = new VeterinarioDAO();
                Veterinario v = vdao.consultar(rs.getInt("id_vet"));
                c.setVeterinario(v);
                
                c.setDescricao(rs.getString("desc_cons"));
                c.setDiagnostico(rs.getString("diag_cons"));
                c.setValor(rs.getDouble("valor_cons"));
                c.setStatus(rs.getString("status_cons"));

                return c;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR ANIMAIS
    public ArrayList<Consulta> listar() {

        ArrayList<Consulta> consultas = new ArrayList<>();

        String sql = "SELECT * FROM consultas where status_cons <> 'Finalizada'";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Consulta c = new Consulta();

                c.setId(rs.getInt("id_cons"));
                
                ClienteDAO cldao = new ClienteDAO();
                Cliente cl = cldao.consultar(rs.getInt("id_cli"));
                c.setCliente(cl);
                
                AnimalDAO adao = new AnimalDAO();
                Animal a = adao.consultar(rs.getInt("id_ani"));
                c.setAnimal(a);
                
                VeterinarioDAO vdao = new VeterinarioDAO();
                Veterinario v = vdao.consultar(rs.getInt("id_vet"));
                c.setVeterinario(v);
                
                c.setDescricao(rs.getString("desc_cons"));
                c.setDiagnostico(rs.getString("diag_cons"));
                c.setValor(rs.getDouble("valor_cons"));
                c.setStatus(rs.getString("status_cons"));

                consultas.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return consultas;
    }
    
    public ArrayList<Consulta> listarParaCliente(int id) {

        ArrayList<Consulta> consultas = new ArrayList<>();

        String sql = "SELECT * FROM consultas where id_cli = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, id);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {

                Consulta c = new Consulta();

                c.setId(rs.getInt("id_cons"));
                
                ClienteDAO cldao = new ClienteDAO();
                Cliente cl = cldao.consultar(rs.getInt("id_cli"));
                c.setCliente(cl);
                
                AnimalDAO adao = new AnimalDAO();
                Animal a = adao.consultar(rs.getInt("id_ani"));
                c.setAnimal(a);
                
                VeterinarioDAO vdao = new VeterinarioDAO();
                Veterinario v = vdao.consultar(rs.getInt("id_vet"));
                c.setVeterinario(v);
                
                c.setDescricao(rs.getString("desc_cons"));
                c.setDiagnostico(rs.getString("diag_cons"));
                c.setValor(rs.getDouble("valor_cons"));
                c.setStatus(rs.getString("status_cons"));

                consultas.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return consultas;
    }
    
    public ArrayList<Consulta> listarParaVeterinario(int id) {

        ArrayList<Consulta> consultas = new ArrayList<>();

        String sql = "SELECT * FROM consultas WHERE id_vet = ? "
                   + "AND status_cons = 'Finalizada'";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Consulta c = new Consulta();

                c.setId(rs.getInt("id_cons"));

                ClienteDAO cldao = new ClienteDAO();
                c.setCliente(cldao.consultar(rs.getInt("id_cli")));

                AnimalDAO adao = new AnimalDAO();
                c.setAnimal(adao.consultar(rs.getInt("id_ani")));

                VeterinarioDAO vdao = new VeterinarioDAO();
                c.setVeterinario(vdao.consultar(rs.getInt("id_vet")));

                c.setDescricao(rs.getString("desc_cons"));
                c.setDiagnostico(rs.getString("diag_cons"));
                c.setValor(rs.getDouble("valor_cons"));
                c.setStatus(rs.getString("status_cons"));

                consultas.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return consultas;
    }
    
}