package persi;

import java.util.Objects;

public final class Neznayka extends Character{
    public Neznayka(String name) {
        super(name);
        this.setAge((int) (Math.random() * 19) + 12);
        this.setGrowth((int) (Math.random() * 50) + 150);
        setReadyOrNot(Objects.requireNonNull(chooseRandomItem()).equals(Item.CARD));
    }
    @Override
    public void printDescription(){
        System.out.println("""
                Незнайка был добрым малым, но также и весьма неуклюжим, из-за чего он \n
                
                часто влипал в неприятности. В этот раз его вины не было ни в чем - он просто \n
                
                оказался не в том месте, не в то время\s""");
    }

    @Override
    public  boolean doYes(){
        return this.getReadyOrNot();
    }
}
