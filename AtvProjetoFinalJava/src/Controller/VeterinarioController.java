package Controller;

import java.util.ArrayList;

public class VeterinarioController {
    
    private DAO.VeterinarioDAO veterinarioDAO;

    public VeterinarioController() {
        veterinarioDAO = new DAO.VeterinarioDAO ();
    }

    public void cadastrar(Model.Veterinario veterinario) {
        veterinarioDAO.cadastrar(veterinario);
    }

    public void editar(Model.Veterinario veterinario) {
        veterinarioDAO.editar(veterinario);
    }

    public void excluir(int id) {
        veterinarioDAO.excluir(id);
    }

    public Model.Veterinario consultar(int id) {
        return veterinarioDAO.consultar(id);
    }

    public ArrayList<Model.Veterinario> listar() {
        return veterinarioDAO.listar();
    }

}
