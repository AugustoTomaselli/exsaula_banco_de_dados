package exs1;

public class Candidato {
    private String nome;
    private double notatecnica;
    private int anosExperiencia;

    public Candidato(String nome, double notatecnica, int anosExperiencia) {
        this.nome = nome;
        this.notatecnica = notatecnica;
        this.anosExperiencia = anosExperiencia;
    }

    @Override
    public String toString() {
        return String.format("Nome = %s | Nota =%.1f | Anos de Experiencia =%d",nome,notatecnica,anosExperiencia);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNotatecnica() {
        return notatecnica;
    }

    public void setNotatecnica(double notatecnica) {
        this.notatecnica = notatecnica;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }
}
