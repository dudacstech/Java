
public class telefonecelular {

    private String marca;
    private String modelo;
    private String cor;
    private int armazenamento;
    private double preco;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getArmazenamento() {
        return armazenamento;
    }

    public void setArmazenamento(int armazenamento) {
        this.armazenamento = armazenamento;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public static void main(String[] args) {

        telefonecelular celular = new telefonecelular();

        celular.setMarca("Samsung");
        celular.setModelo("Galaxy A55");
        celular.setCor("Azul");
        celular.setArmazenamento(256);
        celular.setPreco(2199.90);

        System.out.println("Marca: " + celular.getMarca());
        System.out.println("Modelo: " + celular.getModelo());
        System.out.println("Cor: " + celular.getCor());
        System.out.println("Armazenamento: " + celular.getArmazenamento() + "GB");
        System.out.println("Preço: R$ " + celular.getPreco());
    }
}
