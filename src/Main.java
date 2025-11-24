import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int vitorias;
        int derrotas;
        String nivel = "Ferro";

        Scanner sc = new Scanner(System.in);
        System.out.print("Insira o número de vitórias: ");
        vitorias = sc.nextInt();

        System.out.print("Insira o número de derrotas: ");
        derrotas = sc.nextInt();

        int saldo = vitorias - derrotas;

        if (saldo <= 20) {
            nivel = "Bronze";
        } else if (saldo <= 50) {
            nivel = "Prata";
        } else if (saldo <= 80) {
            nivel = "Ouro";
        } else if (saldo <= 90) {
            nivel = "Platina";
        } else if (saldo <= 100) {
            nivel = "Lendário";
        } else nivel = "Imortal";

        System.out.println("O Herói tem de saldo de " + saldo + " está no nível de " + nivel);
    }
}