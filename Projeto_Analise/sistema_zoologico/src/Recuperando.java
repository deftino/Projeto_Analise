public class Recuperando implements EstadoSaude{

    @Override
    public boolean podeVisita() {
        return false;
    }

    @Override
    public boolean needVet() {
        return false;
    }

    @Override
    public String getNome() {
        return "Recuperando";
    }
    
}
