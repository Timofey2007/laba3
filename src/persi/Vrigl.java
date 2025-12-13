package persi;

import java.util.Objects;

public final class Vrigl extends Character{
      public Vrigl(String name) {
        super(name);
        this.setAge((int) (Math.random() * 35) + 40);
        this.setGrowth((int) (Math.random() * 50) + 150);
        setReadyOrNot(Objects.requireNonNull(chooseRandomItem()).equals(Item.FOLDER));

      }

    @Override
    public void printDescription(){
        System.out.println("""
                Сколько Вригль себя помнит, во всех ситуациях он всегда искал истину. \n
                
                Эти поиски дали ему так называемую 'чуйку', приобретаемую годами. Но увы, \n
                
                закон часто требовал другого и невиновные оказывались злостными преступниками, \n
                
                в то время как настоящие правонарушители разгуливали по улицам. И сейчас он \n
                видел перед собой одну из таких невинных жертв. Он понимал, что в рамках закона \n
                у него нет шансов спасти его. Правда весьма парадоксально было то, что \n
                он был сильно подвержен влиянию погоды, что делало его решения иногда весьма \n
                неоднозначными\s""");
    }

    @Override
    public  boolean doYes(){
        return this.getReadyOrNot();
    }
}
