package DAO;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexao {
    
    private static final String bd = "pfj_veterinario";
    private static final String usuario = "root";
    private static final String senha = "";
    
    public static Connection conectar() throws SQLException{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost/" + bd, usuario, senha);
        } catch(ClassNotFoundException erro){
            System.out.print("Erro na conexão: " + erro);
            return null;
        }
    }
}
