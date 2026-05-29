public abstract class Animal{
    private String nome;
    private int idade;
    private String especie;
    private Categoria cat;
    private String tipo;
    private double peso;
    private Habitat hab;
    private EstadoSaude estado;
    private int id;
    
    public Animal(Categoria cat, String nome, int idade, String especie, String tipo, 
                  double peso, Habitat hab, EstadoSaude estado, int id) {
        this.cat = cat;
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
        this.tipo = tipo;
        this.peso = peso;
        this.hab = hab;
        this.estado = estado;
        this.id = id;
    }

    public boolean podeVisita() {
        return this.estado.podeVisita();
    }
    
    public boolean needVet() {
        return this.estado.needVet();
    }
   
    public String getNomeEstado() {
       return this.estado.getNome();
        
    }
    
    public void setEstado(EstadoSaude novoEstado){
             this.estado = novoEstado;
    }
    
    public int getId(){
        return this.id;
    }
    
}
