package persi;

import java.util.Objects;

public final class Drigl extends Character {
    public Drigl(String name) {
        super(name);
        this.setAge((int) (Math.random() * 30) + 25);
        this.setGrowth((int) (Math.random() * 50) + 150);
        setReadyOrNot(Objects.requireNonNull(chooseRandomItem()).equals(Item.FOLDER));
    }

    @Override
    public void printDescription(){
        System.out.println("Вригль был прилежным полицейским, любящим свою " +
                "\nстрану и искренне верящим в понятие справедливости. ");
    }

    @Override
    public  boolean doYes(){
        return this.getReadyOrNot();
    }
}
