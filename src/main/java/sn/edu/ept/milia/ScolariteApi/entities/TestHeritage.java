package sn.edu.ept.milia.ScolariteApi.entities;

public class TestHeritage {
    public static void main(String[] args) {
        Animal animal = new Animal("Lion");
        System.out.println(animal.toString());
        System.out.println(animal);
        System.out.println(animal+"");
        System.out.println("##############");
        Lion l = new Lion("Gaindé");

        System.out.println(l);
    }
}
