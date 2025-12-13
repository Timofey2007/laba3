package persi;

import general.VarPiece;
import java.util.ArrayList;

public abstract class Character implements VarPiece {
    private final String name;
    private int age;
    private int growth;
    protected abstract boolean doYes();
    private boolean readyOrNot;
    protected ArrayList<Item> things = new ArrayList<>();

    public Character(String name) {
        this.name = name;
        things.add(Item.PISTOL);
        things.add(Item.FOLDER);
        things.add(Item.CARD);
    }

    public String getName() {
        return name;
    }

    public boolean getReadyOrNot() {
        return readyOrNot;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGrowth(int growth) {
        this.growth = growth;
    }

    public void setReadyOrNot(boolean readyOrNot) {
        this.readyOrNot = readyOrNot;
    }

    private int calculateSpeed() {
        double ageFactor = 1.0 - Math.abs(this.age - 25) * 0.02;
        double growthFactor = 1.0 - Math.abs(this.growth - 180) * 0.01;
        return (int) Math.abs(8.0 * ageFactor * growthFactor);
    }

    public int getSpeed() {
        return calculateSpeed();
    }

    public static int getMax(Character ch1, Character ch2) {
        return Math.max(1000 / ch1.getSpeed(), 1000 / ch2.getSpeed());
    }

    public int getPower() {
        double ageFactor = Math.min(this.age / 25.0, 1.0);
        double growthFactor = this.growth / 200.0;
        return ((int) (ageFactor + growthFactor) * getSpeed());
    }

    public Item chooseRandomItem() {
        return things.isEmpty() ? null : things.get((int) (Math.random() * things.size()));
    }

    public boolean hasItem(String itemName) {
        for (Item item : things) {
            if (item.name().equals(itemName)) {
                return true;
            }
        }
        return false;
    }
    public Item useItem(String itemName) {
        return hasItem(itemName) ? things.stream()
                .filter(item -> item.name().equals(itemName))
                .findFirst()
                .orElse(null) : null;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Character character = (Character) obj;
        return age == character.age &&
                growth == character.growth &&
                java.util.Objects.equals(name, character.name);
    }
    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, age, growth);
    }
    @Override
    public String toString() {
        return String.format("%s{name='%s', age=%d, growth=%d, power=%d}",
                getClass().getSimpleName(), name, age, growth, getPower());
    }
    @Override
    public void printDescription() {
        // Пустая реализация
    }
}