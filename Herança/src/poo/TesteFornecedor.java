package poo;
public class TesteFornecedor {
    public static void main(String[] args) {
        Fornecedor f1 = new Fornecedor("Loja A", "Rua 1", "1111", 5000, 1000);
        Fornecedor f2 = new Fornecedor("Loja B", "Rua 2", "2222", 8000, 3000);
        System.out.println(f1);
        System.out.println(f2);
    }
}