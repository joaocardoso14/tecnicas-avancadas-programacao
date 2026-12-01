package Controller;

import java.util.ArrayList;

public class AnimalController {
    
    private DAO.AnimalDAO animalDAO;

    public AnimalController() {
        animalDAO = new DAO.AnimalDAO();
    }

    public void cadastrar(Model.Animal animal) {
        animalDAO.cadastrar(animal);
    }

    public void editar(Model.Animal animal) {
        animalDAO.editar(animal);
    }

    public void excluir(int id) {
        animalDAO.excluir(id);
    }

    public Model.Animal consultar(int id) {
        return animalDAO.consultar(id);
    }

    public ArrayList<Model.Animal> listar() {
        return animalDAO.listar();
    }

}
