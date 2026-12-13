package br.com.levelupfit.model.exercicio;

public class GrupoMuscular {

    private static final String[] GRUPOS = {
            "Peito",
            "Costas",
            "Ombros",
            "Bíceps",
            "Tríceps",
            "Antebraço",
            "Abdômen",
            "Quadríceps",
            "Posterior de coxa",
            "Glúteos",
            "Panturrilha"
    };

    public static int getQuantidade() {
        return GRUPOS.length;
    }

    public static String getGrupo(int indice) {
        if (indice < 0 || indice >= GRUPOS.length) {
            throw new IllegalArgumentException(
                    "Grupo muscular inválido!"
            );
        }

        return GRUPOS[indice];
    }

    public static String[] getGrupos() {
        return GRUPOS.clone();
    }

    public static int buscarGrupo(String nome) {

        for (int i = 0; i < GRUPOS.length; i++) {

            if (GRUPOS[i].equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return -1;
    }
}
