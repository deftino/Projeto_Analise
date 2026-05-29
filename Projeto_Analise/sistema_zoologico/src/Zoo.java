import java.util.ArrayList;

public class Zoo {

    private ArrayList<Habitat> habitats = new ArrayList<>();
    private ArrayList<Funcionario> funcionarios = new ArrayList<>();

    public Habitat criarHabitat(String nome, int cap, int id, int capAtual){
        return new Habitat(nome, cap, id, 0);
    }
    public void addHabitat(String nome, int cap, int id, int capAtual){
       this.habitats.add(criarHabitat(nome, cap, id, capAtual));
    }
    public Habitat busHabitat(int id) {
    for (Habitat habitat : habitats) {
        if (habitat.getId() == id) {
            return habitat;
           }
        }
       return null;
    }
    public void delHabitat(int id){
       Habitat habitat = busHabitat(id);
       if(habitat != null){
         this.habitats.remove(habitat);
       } else{
        return;
       }
       
    }
    
    public ArrayList<Animal> getAnimaisSaudaveis() {
    ArrayList<Animal> saudaveis = new ArrayList<>();
    for (Habitat hab : this.habitats) {
        for (int i = 0; i < hab.getCurCap(); i++) {
            Animal a = hab.getAnimalbyKey(i); // ajuste conforme sua busca
            if (a != null && a.podeVisita()) {
                saudaveis.add(a);
            }
        }
    }
    return saudaveis;
}

public void addFuncionario(Funcionario f) {
    this.funcionarios.add(f);
}
    
}
