package entities;

public class User {

    private String name;
    private String email;
    private String password;
    private int age;

    public User(){

    }

    public User(String name, String email, String password, int age){
        this.name = name;
        this.email = email;
        this.password = password;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public String setName(String name){
        this.name = name;
    }

    public String getEmail(){
        return email;
    }

    public String setEmail(String email){
        this.email = email;
    }

    public String getPass(String password){
        return password;
    }

    public int getAge(){
        return age;
    }

    public int setAge(int age){
        this.age = age;
    }

}