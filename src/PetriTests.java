public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe microbe = new Microbe("Bob", "E.coli", 90, 1.5);

        check("Constructor stores energy", microbe.getEnergy() == 90);
        check("Constructor stores size", microbe.getSize() == 1.5);
        check("Eating increases energy", microbe.eat(5) && microbe.getEnergy() == 95);
        check("Metabolism rounds up", microbe.metabolism() == 5);

        Microbe boundary = new Microbe("Edge", "Species", 100, 0.5);
        check("Energy does not exceed 100",
                boundary.eat(Integer.MAX_VALUE) && boundary.getEnergy() == 100);
        check("Minimum size is accepted", boundary.setSize(0.5));
        check("Maximum size is accepted", boundary.setSize(10.0));
        check("Zero energy microbe starts alive",
                new Microbe("Zero", "E.coli", 0, 1.0).isAlive());

        check("Blank name is rejected", !microbe.setName(" "));
        check("Null name is rejected", !microbe.setName(null));
        check("Size below range is rejected", !microbe.setSize(0.49));
        check("NaN size is rejected", !microbe.setSize(Double.NaN));

        Microbe invalid = new Microbe("", "", 150, -2.0);
        check("Invalid constructor values use defaults",
                invalid.getName().equals("microbe")
                && invalid.getSpecies().equals("unknown")
                && invalid.getEnergy() == 50
                && invalid.getSize() == 1.0);

        Microbe parent = new Microbe("Parent", "E.coli", 81, 1.0);
        Microbe daughter = parent.divide();
        check("Division creates a daughter", daughter != null);
        check("Odd energy is split using integer division",
                parent.getEnergy() == 40 && daughter.getEnergy() == 40);
        check("Daughter generation increases",
                daughter != null && daughter.getGeneration() == 2);

        Microbe zero = new Microbe("Zero", "E.coli", 0, 1.0);
        zero.live();
        check("Zero-energy microbe dies after live()", !zero.isAlive());

        PetriDish dish = new PetriDish("Test Dish", 1);
        check("Dish accepts a microbe", dish.add(microbe));
        check("Dish rejects a microbe when full", !dish.add(boundary));
        check("Invalid index returns null", dish.get(-1) == null);

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
