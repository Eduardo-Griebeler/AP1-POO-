import java.util.Scanner;

public class SistemaLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String loginCorreto = "java8";
        String senhaCorreta = "java8";

        for (int i = 1; i <= 3; i++) {
            System.out.print("Login: ");
            String login = sc.nextLine();
            System.out.print("Senha: ");
            String senha = sc.nextLine();

            if (login.equals(loginCorreto) && senha.equals(senhaCorreta)) {
                System.out.println("Acesso permitido!");
                sc.close();
                return;
            } else {
                System.out.println("Login ou senha incorretos. Tentativa " + i + " de 3.");
            }
        }

        System.out.println("Número máximo de tentativas excedido. Acesso bloqueado.");
        sc.close();
    }
}
