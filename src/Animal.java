/**
 * Classe que representa um animal com nome e idade.
 *
 * @author VitorVT9 alias Vitor
 * @version 1.0
 * **/

public class Animal {
    private String name;
    private int age;

    // Getter e Setter para nome
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter e Setter para idade
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static void main(String[] args) {
        Animal cat =  new Animal();

        cat.setName("Majin");
        cat.setAge(3);

        System.out.println("Nome: " + cat.getName());
        System.out.println("Idade: " + cat.getAge() + " anos");
    }
}