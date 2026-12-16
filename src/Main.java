public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dastan's Petri Lab", 20);

        dish.add(new Microbe("Dastan", "E.coli", 100, 0.5));
        dish.add(new Microbe("Fragile", "B.subtilis", 4, 10.0));
        dish.add(new Microbe("Alice", "E.coli", 65, 1.0));
        dish.add(new Microbe("Boris", "B.subtilis", 75, 1.5));
        dish.add(new Microbe("Charlie", "E.coli", 50, 2.0));

        Microbe invalid = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input: " + invalid);
        System.out.println();

        dish.printReport();

        for (int tick = 1; tick <= 8; tick++) {
            if (tick == 2 || tick == 5) {
                dish.feedAll(20);
                System.out.println("Feeding all microbes before tick " + tick);
            }

            int daughters = dish.tick();
            System.out.println("New microbes in tick " + tick + ": " + daughters);
            dish.printReport();

            if (tick == 3) {
                System.out.println("Dead microbes removed: " + dish.removeDead());
                dish.printReport();
            }
            System.out.println();
        }

        System.out.println("Final dish: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
