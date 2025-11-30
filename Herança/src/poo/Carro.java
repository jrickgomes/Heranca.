package poo;
public class Carro extends Veiculo {
    private int quantidadePortas;
    public Carro() {
        super();
        this.quantidadePortas = 4;
    }
    public Carro(String marca, String modelo, int quantidadePortas) {
        super(marca, modelo);
        this.quantidadePortas = quantidadePortas;
    }
    public int getQuantidadePortas() {
        return quantidadePortas;
    }
    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }
    public void exibirInfo() {
        System.out.println("Carro: " + getMarca() + " " + getModelo() + " " + quantidadePortas + " portas");
    }
}