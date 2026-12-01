package Controller;

import java.util.ArrayList;

public class ClienteController {
    
    private DAO.ClienteDAO clienteDAO;

    public ClienteController() {
        clienteDAO = new DAO.ClienteDAO();
    }

    public void cadastrar(Model.Cliente cliente) {
        clienteDAO.cadastrar(cliente);
    }

    public void editar(Model.Cliente cliente) {
        clienteDAO.editar(cliente);
    }

    public void excluir(int id) {
        clienteDAO.excluir(id);
    }

    public Model.Cliente consultar(int id) {
        return clienteDAO.consultar(id);
    }

    public ArrayList<Model.Cliente> listar() {
        return clienteDAO.listar();
    }

}
