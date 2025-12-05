package h3;

public class H3_main {

    public static void main(String[] args) {
        
        Mensch person1 = new Mensch();
        person1.setName("Hubert");
        person1.setGebJahr(1990);
        person1.setAlter(2025 - person1.getGebJahr());
        
        
            System.out.println("Name: " + person1.getName());
            System.out.println("Geburtsjahr: " + person1.getGebJahr());
            System.out.println("Alter: " + person1.getAlter());
    }
}
