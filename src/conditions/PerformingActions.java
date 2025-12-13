package conditions;

import persi.Character;

public class PerformingActions {
    private static final int windowStable = 10;

    public void checkWindow(Character ch1) {
        // windowStable и сила персонажа
        int attempts = windowStable - (ch1.getPower() / 10);
        if (attempts < 1) attempts = 1;

        // возраст растет от прыжков
        ch1.setAge(ch1.getAge() + attempts);
        System.out.println(ch1.getName() + " (сила: " + ch1.getPower() + ") прыгает на окне. ");
        System.out.println("Потребовалось " + attempts + " попыток. Он спас незнайку сбежав с ним из зала суда и уехал жить "+
                "с ним на теплые острова, где дай Бог знают, что такое гражданство. Конец!!!");
    }

    public void confession(Character ch1) {
        ch1.setReadyOrNot(false);

        System.out.println(ch1.getName() + " признался в краже. Его посадили, а Незнайку отпустили. Конец!!!");
    }

    public void card(Character ch1) {
        boolean canUse = ch1.hasItem("карточка-реверс") && ch1.getPower() > 50;
        if (canUse) {
            ch1.setReadyOrNot(true);
        }
        System.out.println("Карта " + (canUse ? "сработала" : "не сработала"));
    }
}