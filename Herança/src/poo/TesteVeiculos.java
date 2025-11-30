package poo;
public class TesteVeiculos {
    public static void main(String[] args) {
        Veiculo[] garage = new Veiculo[4];
        garage[0] = new Carro("VW", "Gol", 4);
        garage[1] = new Moto("Honda", "CB500", 500);
        garage[2] = new Carro("Fiat", "Uno", 2);
        garage[3] = new Moto("Yamaha", "YBR", 160);
        for (Veiculo v : garage) {
            v.exibirInfo();
        }
    }
}