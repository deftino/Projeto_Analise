public class Guia extends Funcionario{
    private String idioma;
    public Guia(int id, String cpf, String nome, String idioma){
        super(id, cpf, nome);
        this.idioma = idioma;
    }
}
