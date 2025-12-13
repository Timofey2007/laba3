package persi;


public final class Moskit extends Character{
    public Moskit(String name) {
        super(name);
        this.setAge((int) (Math.random() * 19) + 12);
        this.setGrowth((int) (Math.random() * 50) + 150);
        setReadyOrNot(true);

    }
    @Override
    public void printDescription(){
        System.out.println("Москит был очень эмоциональной персоной, что иногда мешало его " +
                "\nновым знакомствам, но Незнайка принимал его таким каким был, что второй " +
                "невероятно ценил.");
    }

    @Override
    public  boolean doYes(){
        return this.getReadyOrNot();
    }

}
