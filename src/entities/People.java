package entities;

public class People {

    private String name;    // Nome da pessoa
    private int age;        // Idade da pessoa
    private double height;  // Altura da pessoa

    // Construtor da classe que inicializa os atributos
    public People(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    // Retorna o nome da pessoa
    public String getName() {
        return name;
    }

    // Altera o nome da pessoa
    public void setName(String name) {
        this.name = name;
    }

    // Retorna a idade da pessoa
    public int getAge() {
        return age;
    }

    // Altera a idade da pessoa
    public void setAge(int age) {
        this.age = age;
    }

    // Retorna a altura da pessoa
    public double getHeight() {
        return height;
    }

    // Altera a altura da pessoa
    public void setHeight(double height) {
        this.height = height;
    }
}