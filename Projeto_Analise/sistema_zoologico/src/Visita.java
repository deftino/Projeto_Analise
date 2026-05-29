import java.util.List;

public class Visita {
    private List<Visitante> visitantes;
    private Guia guia;
    private List<Animal> animaisVisiveis;
    
    public Visita(List<Visitante> vi, Guia gi, List<Animal> ani){
         this.visitantes = vi;
         this.guia = gi;
         this.animaisVisiveis = ani;
    }
}
