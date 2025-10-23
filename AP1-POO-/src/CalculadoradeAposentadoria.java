import java.util.Scanner;

public class CalculadoraAposentadoria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe sua idade: ");
        int idade = sc.nextInt();

        System.out.print("Informe seu sexo (M/F): ");
        String sexo = sc.next().toUpperCase();

        System.out.print("Informe seus anos de contribuição: ");
        int contribuicao = sc.nextInt();

        boolean podeAposentar = false;
        int faltaIdade = 0;
        int faltaContrib = 0;

        if (sexo.equals("M")) {
            if (idade >= 65 || contribuicao >= 35) {
                podeAposentar = true;
            } else {
                faltaIdade = 65 - idade;
                faltaContrib = 35 - contribuicao;
            }
        } else if (sexo.equals("F")) {
            if (idade >= 62 || contribuicao >= 30) {
                podeAposentar = true;
            } else {
                faltaIdade = 62 - idade;
                faltaContrib = 30 - contribuicao;
            }
        }

        if (podeAposentar) {
            System.out.println("Você já pode se aposentar!");
        } else {
            System.out.println("Faltam " + Math.max(faltaIdade, 0) + " anos de idade ou " 
                    + Math.max(faltaContrib, 0) + " anos de contribuição.");
        }

        sc.close();
    }
}
