import javax.jws.soap.SOAPBinding;

public class App {
    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.run();
        horse.jump();
        horse.swim();
        String name = Horse.name;
        System.out.println(name);
        horse.breaststrokeSwim();
    }
}
