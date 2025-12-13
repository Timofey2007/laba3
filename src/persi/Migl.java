package persi;

import java.util.Objects;

public final class Migl extends Character{
    public Migl(String name) {
        super(name);
        this.setAge((int) (Math.random() * 30) + 25);
        this.setGrowth((int) (Math.random() * 50) + 150);
        setReadyOrNot(Objects.requireNonNull(chooseRandomItem()).equals(Item.PISTOL));

    }

    @Override
    public void printDescription(){
        System.out.println("""
                Хоть Мигль и был полицейским, одними должностными обязанностями он \n
                
                никогда не ограничивался: он брался только за мелкие преступления(как в нашем \n
                
                случае) и старался особо не ввязываться в конфликты, помогал любым нуждающимся \n
                и делал это даже по своим выходным. \nЭто, можно сказать, выделяло\s
                его из общей толпы""");
    }

    @Override
    public  boolean doYes(){
        return this.getReadyOrNot();
    }
}
