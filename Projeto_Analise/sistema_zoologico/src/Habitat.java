public class Habitat {
    private String nome;
    private int cap;
    private int id;
    private int capAtual;
    private Animal[] animais;

    public Habitat(String nome, int cap, int id, int capAtual){
          this.nome = nome;
          this.cap = cap;
          this.id = id;
          this.capAtual = capAtual;
          this.animais = new Animal[cap];
    }

    public void addAnimal(Animal x){
        if(this.cap>this.capAtual){
            for(int i = 0; i < this.capAtual; i++){
                if(this.animais[i].getId()==x.getId()){
                    System.out.println("Animal com mesmo id já está nesse Habitat!");
                    return;
                }
            }
            this.animais[capAtual] = x;
            this.capAtual++;
        } else{
            System.out.println("Capacidade máxima atingida!");
            return;
        }
    }
    public void remAnimal(Animal x, int id){
        if(this.animais!=null){
            for(int i = 0; i<this.capAtual; i++){
                if(animais[i].getId()==id){
                    animais[i] = null;
                    for(int j = i; j < this.capAtual; j++){
                        animais[j]=animais[j+1];

                    }
                    this.animais[this.capAtual-1]=null;
                    this.capAtual--;
                    return;
                }
                System.out.println("Animal não encontrado!");
            }
        } else{
            System.out.println("Esse Habitat está vazio!");
            return;
        }
    } 
    public Animal busAnimal(int id){
       for(int i = 0; i<this.capAtual; i++){
          if(this.animais[i].getId()==id){
            return animais[i];
          }
       }
       System.out.println("Animal não encontrado!");
       return null;
    }
    public Animal getAnimalbyKey(int i){
        return this.animais[i];
    }

    public String getNome(){
      return this.nome;
    }
        public int getMaxCap(){
        return this.cap;
    }
    public int getCurCap(){
        return this.capAtual;
    }
    public int getId(){
        return this.id;
    }
}
