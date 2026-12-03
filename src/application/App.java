package application;

import java.util.Scanner;
import entities.User;
import services.UserService;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Iniciando teste de maioridade...");

        Scanner sc = new Scanner(System.in);
        UserService service = new UserService();
        User user = null;
            
        
        while(true) {
            System.out.println("Nome: ");
            String name = sc.nextLine();

            System.out.println("E-mail: ");
            String email = sc.nextLine();

            System.out.println("Senha: ");
            String password = sc.nextLine();

            System.out.println("Idade: ");
            int age = sc.nextInt();

            user = new User(name, email, password, age);

            if (service.validate(user)){
                System.out.println("\nTeste concluido!");
                break;
            } else {
                System.out.println("Não foi possivel realizar o teste. Tente novamente!");
            }
        }
        
        

        sc.close();
    }
}
