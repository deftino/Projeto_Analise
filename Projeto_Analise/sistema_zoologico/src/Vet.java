public class Vet extends Funcionario{
     public static final int SAUDAVEL = 0;
     public static final int DOENTE = 1;
     public static final int QUARENTENA = 2;
     public static final int RECUPERANDO = 3;
     public String especialidade;

     public Vet(int id, String cpf, String nome, String especialidade){
        super(id, cpf, nome);
        this.especialidade = especialidade;
    }

     public void consulta(Animal x, int resultado){
          switch(resultado){
            case 0: {x.setEstado(new Saudavel()); break;}
            case 1: {x.setEstado(new Doente()); break;}
            case 2: {x.setEstado(new Quarentena()); break;}
            case 3: {x.setEstado(new Recuperando()); break;}
            default: {throw new IllegalArgumentException("Número não válido");}
          }
     }
   
}
