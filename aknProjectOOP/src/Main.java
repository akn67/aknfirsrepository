import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Food burger = new Food("Burger", 1799);

        System.out.println(burger.name);
        System.out.println(burger.coast);

        Food pizza = new Food("Pizza", 2499);

        System.out.println(pizza.name);
        System.out.println(pizza.coast);
    }
}