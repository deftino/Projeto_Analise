public enum Categoria {
    AVE {
        @Override
        public Animal criar(String nome, int idade, String especie, double peso, Habitat hab, EstadoSaude est, int id) {
            return new Ave(0, nome, idade, especie, "Ave", peso, hab, est, id);
        }
    },
    MAMIFERO {
        @Override
        public Animal criar(String nome, int idade, String especie, double peso, Habitat hab, EstadoSaude est, int id) {
            return new Mamifero(1, nome, idade, especie, "mamifero", peso, hab, est, id);
        }
    },
    REPTIL {
        @Override
        public Animal criar(String nome, int idade, String especie, double peso, Habitat hab, EstadoSaude est, int id) {
            return new Reptil(2, nome, idade, especie, "reptil", peso, hab, est, id);
        }
    },
    PEIXE {
        @Override
        public Animal criar(String nome, int idade, String especie, double peso, Habitat hab, EstadoSaude est, int id) {
            return new Peixe(3, nome, idade, especie, "peixe", peso, hab, est, id);
        }
    };

    public abstract Animal criar(String nome, int idade, String especie, double peso, Habitat hab, EstadoSaude est, int id);
}