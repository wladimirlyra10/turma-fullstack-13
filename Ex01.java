import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o preco da fatia de bolo:");
        double precoFatia = sc.nextDouble();

        System.out.println("Digite o valor disponivel:");
        double valorDisponivel = sc.nextDouble();

        if (valorDisponivel >= precoFatia) {
            System.out.println("Compra aprovada! Pode saborear o doce.");
        } else {
            double valorFaltante = precoFatia - valorDisponivel;
            System.out.printf("Saldo insuficiente. Faltam R$ %.2f%n", valorFaltante);
        }

        sc.close();
    }
}
