public class Saudavel implements EstadoSaude{

    @Override
    public boolean podeVisita() {
        return true;
    }

    @Override
    public boolean needVet() {
        return false;
    }

    @Override
    public String getNome() {
        return "Saudável";
    }
    

}
