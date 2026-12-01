package Controller;

import DAO.ConsultaDAO;
import Model.Consulta;
import java.util.ArrayList;

public class ConsultaController {
    
    private ConsultaDAO consultaDAO;

    public ConsultaController() {
        consultaDAO = new ConsultaDAO();
    }

    public void cadastrar(Consulta consulta) {
        consultaDAO.cadastrar(consulta);
    }

    public void editar(Consulta consulta) {
        consultaDAO.editar(consulta);
    }

    public void excluir(int id) {
        consultaDAO.excluir(id);
    }

    public Consulta consultar(int id) {
        return consultaDAO.consultar(id);
    }

    public ArrayList<Consulta> listar() {
        return consultaDAO.listar();
    }

}
