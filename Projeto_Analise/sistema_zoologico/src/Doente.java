public class Doente implements EstadoSaude {

    @Override
    public boolean podeVisita() {
      return false;
    }

    @Override
    public boolean needVet() {
        return true;
    }

    @Override
    public String getNome() {
       return "Doente";
    }
    
}
