public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = (label == null || label.isBlank()) ? "dish" : label;
        int validCapacity = (capacity >= 1 && capacity <= 100) ? capacity : 10;
        slots = new Microbe[validCapacity];
        count = 0;
        tickNumber = 0;
    }

    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return slots[index];
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int added = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null && add(daughter)) {
                added++;
            }
        }

        return added;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];
            if (current.isAlive()
                    && (best == null || current.getEnergy() > best.getEnergy())) {
                best = current;
            }
        }
        return best;
    }

    public double averageEnergy() {
        int total = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                total += slots[i].getEnergy();
                aliveCount++;
            }
        }

        return aliveCount == 0 ? 0.0 : (double) total / aliveCount;
    }

    public int removeDead() {
        int next = 0;
        int removed = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[next] = slots[i];
                next++;
            } else {
                removed++;
            }
        }

        for (int i = next; i < count; i++) {
            slots[i] = null;
        }

        count = next;
        return removed;
    }

    public void printReport() {
        System.out.println("--- " + label + " | tick " + tickNumber
                + " | " + countAlive() + " alive / " + count
                + " in dish (capacity " + slots.length + ") ---");

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }

        System.out.println(toString());
    }

    @Override
    public String toString() {
        return String.format(
            "%s: %d/%d microbes, %d alive, avg energy %.1f",
            label, count, slots.length, countAlive(), averageEnergy()
        );
    }
}
