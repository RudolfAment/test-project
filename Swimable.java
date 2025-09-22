public interface Swimable {
    void swim();

    default void breaststrokeSwim() {
        System.out.println("breaststrokeSwim");
    }
}
