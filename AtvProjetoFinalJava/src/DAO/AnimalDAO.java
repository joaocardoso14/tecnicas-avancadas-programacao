package DAO;

import Model.Animal;
import DAO.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AnimalDAO {
    
    // CADASTRAR ANIMAL
    public void cadastrar(Animal animal) {

        String sql = "INSERT INTO animal "
                + "(nome_ani, especie_ani, raca_ani, peso_ani, "
                + "porte_ani, idade_ani, sexo_ani, id_cli) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DAO.Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, animal.getNome());
            stmt.setString(2, animal.getEspecie());
            stmt.setString(3, animal.getRaca());
            stmt.setDouble(4, animal.getPeso());
            stmt.setString(5, animal.getPorte());
            stmt.setInt(6, animal.getIdade());
            stmt.setString(7, animal.getSexo());
            stmt.setInt(8, animal.getCliente().getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EDITAR ANIMAL
    public void editar(Animal animal) {

        String sql = "UPDATE animal SET "
                + "nome_ani = ?, especie_ani = ?, "
                + "raca_ani = ?, peso_ani = ?, "
                + "porte_ani = ?, idade_ani = ?, "
                + "sexo_ani = ?"
                //+ ", id_cli = ? "
                + "WHERE id_ani = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, animal.getNome());
            stmt.setString(2, animal.getEspecie());
            stmt.setString(3, animal.getRaca());
            stmt.setDouble(4, animal.getPeso());
            stmt.setString(5, animal.getPorte());
            stmt.setInt(6, animal.getIdade());
            stmt.setString(7, animal.getSexo());
            //stmt.setInt(8, animal.getCliente().getId());
            stmt.setInt(8, animal.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EXCLUIR ANIMAL
    public void excluir(int id) {

        String sql = "DELETE FROM animal WHERE id_ani = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CONSULTAR ANIMAL
    public Animal consultar(int id) {

        String sql = "SELECT * FROM animal WHERE id_ani = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Animal animal = new Animal();

                animal.setId(rs.getInt("id_ani"));
                animal.setNome(rs.getString("nome_ani"));
                animal.setEspecie(rs.getString("especie_ani"));
                animal.setRaca(rs.getString("raca_ani"));
                animal.setPeso(rs.getDouble("peso_ani"));
                animal.setPorte(rs.getString("porte_ani"));
                animal.setIdade(rs.getInt("idade_ani"));
                animal.setSexo(rs.getString("sexo_ani"));

                return animal;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR ANIMAIS
    public ArrayList<Animal> listar() {

        ArrayList<Animal> animais = new ArrayList<>();

        String sql = "SELECT * FROM animal";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Animal animal = new Animal();

                animal.setId(rs.getInt("id_ani"));
                animal.setNome(rs.getString("nome_ani"));
                animal.setEspecie(rs.getString("especie_ani"));
                animal.setRaca(rs.getString("raca_ani"));
                animal.setPeso(rs.getDouble("peso_ani"));
                animal.setPorte(rs.getString("porte_ani"));
                animal.setIdade(rs.getInt("idade_ani"));
                animal.setSexo(rs.getString("sexo_ani"));

                animais.add(animal);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return animais;
    }
    
    // LISTAR ANIMAIS DE UM CLIENTE
    public ArrayList<Animal> listarParaCliente(int id) {

        ArrayList<Animal> animais = new ArrayList<>();

        String sql = "SELECT * FROM animal where id_cli = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, id);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {

                Animal animal = new Animal();

                animal.setId(rs.getInt("id_ani"));
                animal.setNome(rs.getString("nome_ani"));
                animal.setEspecie(rs.getString("especie_ani"));
                animal.setRaca(rs.getString("raca_ani"));
                animal.setPeso(rs.getDouble("peso_ani"));
                animal.setPorte(rs.getString("porte_ani"));
                animal.setIdade(rs.getInt("idade_ani"));
                animal.setSexo(rs.getString("sexo_ani"));

                animais.add(animal);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return animais;
    }
}
