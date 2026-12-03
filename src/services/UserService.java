package services;

import entities.User;

public class UserService {
    
    public boolean validate(User user) {

        if (user.getName() == null || user.getName().trim().isEmpty()){
            System.out.print("Por favor, digite o seu nome!");
            return false;
        }

        if (user.getEmail() == null || !user.getEmail().contains("@")){
            System.out.println("E-mail invalido! Digite novamente.");
            return false;
        }

        if (user.getPass() == null || user.getPass().length() < 8){
            System.out.println("A senha deve conter no mínimo 8 caracteres.");
            return false;
        }

        if (user.getAge() >= 18){
            System.out.println("Parabéns " + user.getName() + "! Você está numa nova etapa da vida.");
        } else {
            System.out.println("Aproveite a enquanto é tempo!");
        }

        return true;
    }
}
