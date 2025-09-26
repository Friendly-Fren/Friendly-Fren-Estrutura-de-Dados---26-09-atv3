import java.util.Scanner;

public class progCodAccess {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o código de acesso: ");
        String codigo = scanner.nextLine();

        if ("Admin123".equals(codigo)) {
            System.out.println("✅ Bem-vindo, Administrador!");
        } else if ("User123".equals(codigo)) {
            System.out.println("✅ Bem-vindo, Usuário!");
        } else {
            System.out.println("❌ Senha incorreta.");
        }

        scanner.close();
    }
}