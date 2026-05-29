import java.util.List;

public class ZooFacade {
    private Zoo zoo;
    private Vet vet;

    public ZooFacade(Zoo zoo, Vet vet) {
        this.zoo = zoo;
        this.vet = vet;
    }

    public Animal registrarAnimal(Categoria cat, String nome, int idade,
                                   String especie, double peso, int habitatId, int id) {
        Animal animal = AnimalFactory.criar(cat, nome, idade, especie, peso, null, new Saudavel(), id);
        Habitat hab = zoo.busHabitat(habitatId);
        if (hab == null) throw new IllegalArgumentException("Habitat não encontrado!");
        hab.addAnimal(animal);
        return animal;
    }

    // orquestra: filtra animais visitáveis + cria visita
    public Visita agendarVisita(List<Visitante> visitantes, Guia guia) {
        List<Animal> visiveis = zoo.getAnimaisSaudaveis();
        if (visiveis.isEmpty()) {
            System.out.println("Nenhum animal disponível para visita no momento.");
        }
        return new Visita(visitantes, guia, visiveis);
    }

    public void realizarConsulta(int animalId, int habitatId, int resultado) {
        Animal animal = zoo.busHabitat(habitatId).busAnimal(animalId);
        if (animal == null) throw new IllegalArgumentException("Animal não encontrado!");
        vet.consulta(animal, resultado);
    }
}