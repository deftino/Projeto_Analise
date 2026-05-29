import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Setup
        Zoo zoo = new Zoo();
        Vet vet = new Vet(1, "111.111.111-11", "Dra. Ana", "Fauna selvagem");
        Guia guia = new Guia(2, "222.222.222-22", "Carlos", "Português");
        zoo.addFuncionario(vet);
        zoo.addFuncionario(guia);

        // Habitats
        zoo.addHabitat("Savana", 10, 1, 10);
        zoo.addHabitat("Aquário", 5, 2, 10);

        // Registrar animais via Facade 
        // OBS: Repare na mudança do primeiro parâmetro de cada linha abaixo!
        ZooFacade facade = new ZooFacade(zoo, vet);
        Animal leao  = facade.registrarAnimal(Categoria.MAMIFERO, "Leão",  5, "Panthera leo",   180.0, 1, 1);
        Animal arara = facade.registrarAnimal(Categoria.AVE,      "Arara", 3, "Ara ararauna",     1.2, 1, 2);
        Animal nemo  = facade.registrarAnimal(Categoria.PEIXE,     "Nemo",  1, "Amphiprioninae",   0.1, 2, 3);

        // Consulta veterinária — leão vai para quarentena
        facade.realizarConsulta(1, 1, Vet.QUARENTENA);
        System.out.println(leao.getNomeEstado()); // "Quarentena"

        // Agendar visita — leão não aparece, só arara
        List<Visitante> visitantes = new ArrayList<>();
        visitantes.add(new Visitante("333.333.333-33", "João"));
        Visita visita = facade.agendarVisita(visitantes, guia);
    }
}