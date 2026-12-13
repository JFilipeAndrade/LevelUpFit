package br.com.levelupfit.model.exercicio;

    public class Exercicio implements java.io.Serializable {

        private static final long serialVersionUID = 1L;

        private int id;
        private String nome;
        private String grupoMuscular;
        private String equipamento;
        private String descricao;

        public Exercicio(
                int id,
                String nome,
                String grupoMuscular,
                String equipamento,
                String descricao
        ) {

            this.id = id;
            this.nome = nome;
            this.grupoMuscular = grupoMuscular;
            this.equipamento = equipamento;
            this.descricao = descricao;
        }

        public int getId() {
            return id;
        }

        public String getNome() {
            return nome;
        }

        public String getGrupoMuscular() {
            return grupoMuscular;
        }

        public String getEquipamento() {
            return equipamento;
        }

        public String getDescricao() {
            return descricao;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public void setGrupoMuscular(String grupoMuscular) {
            this.grupoMuscular = grupoMuscular;
        }

        public void setEquipamento(String equipamento) {
            this.equipamento = equipamento;
        }

        public void setDescricao(String descricao) {
            this.descricao = descricao;
        }

        public String toString() {
            return getNome();
        }
    }

