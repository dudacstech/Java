abstract class FestaAniversario {

    private String tema;
    private String local;
    private int convidados;
    private String aniversariante;
    private double custo;

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public int getConvidados() {
        return convidados;
    }

    public void setConvidados(int convidados) {
        this.convidados = convidados;
    }

    public String getAniversariante() {
        return aniversariante;
    }

    public void setAniversariante(String aniversariante) {
        this.aniversariante = aniversariante;
    }

    public double getCusto() {
        return custo;
    }

    public void setCusto(double custo) {
        this.custo = custo;
    }
}

public class Festa extends FestaAniversario {

    public static void main(String[] args) {

        Festa festa = new Festa();

        festa.setTema("Festa Junina");
        festa.setLocal("Casa");
        festa.setConvidados(30);
        festa.setAniversariante("Maria Eduarda");
        festa.setCusto(500);

        System.out.println("Tema: " + festa.getTema());
        System.out.println("Local: " + festa.getLocal());
        System.out.println("Convidados: " + festa.getConvidados());
        System.out.println("Aniversariante: " + festa.getAniversariante());
        System.out.println("Custo: " + festa.getCusto());
    }
}