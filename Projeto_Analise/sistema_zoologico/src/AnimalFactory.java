public class AnimalFactory {

    public static Animal criar(Categoria categoria, String nome, int idade,
                               String especie, double peso, Habitat hab, EstadoSaude estado, int id) { 
        
        if (categoria == null) {
            throw new IllegalArgumentException("Categoria não pode ser nula.");
        }

        EstadoSaude estadoInicial = (estado != null) ? estado : new Saudavel();
        
        // Polimorfismo puro: o enum decide o que criar. Sem ifs, sem switch.
        return categoria.criar(nome, idade, especie, peso, hab, estadoInicial, id);
    }
}