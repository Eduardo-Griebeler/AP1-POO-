import java.util.Scanner;

public class CircuitoResistencias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] resistencias = new double[4];
        double soma = 0;
        double maior = 0;
        double menor = Double.MAX_VALUE;

        for (int i = 0; i < resistencias.length; i++) {
            System.out.print("Digite a resistência " + (i + 1) + ": ");
            resistencias[i] = sc.nextDouble();
            soma += resistencias[i];

            if (resistencias[i] > maior) maior = resistencias[i];
            if (resistencias[i] < menor) menor = resistencias[i];
        }

        System.out.println("Resistência equivalente (série): " + soma + " ohms");
        System.out.println("Maior resistência: " + maior + " ohms");
        System.out.println("Menor resistência: " + menor + " ohms");

        sc.close();
    }
}
