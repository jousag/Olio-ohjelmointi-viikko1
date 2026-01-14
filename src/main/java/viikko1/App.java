package viikko1;

public class App 
{
    public static void main(String[] args)
    {
        Animal animal = new Animal("Musti", "Koira", 5);
        System.out.println("Nimi: " + animal.name);
        System.out.println("Laji: " + animal.species);
        System.out.println("Ikä: " + animal.age);
    }
}
