import java.util.Scanner;

public class EX02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalAgua = 0;

        for (int dia = 1; dia <= 5; dia++) {
            System.out.println("Digite a quantidade de agua bombeada no dia " + dia + ":");
            double litros = sc.nextInt();
            totalAgua += litros;
        }

        System.out.println("Volume total de agua distribuido no periodo: " + totalAgua + " litros.");

        sc.close();
    }
}
