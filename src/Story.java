import conditions.PerformingActions;
import exeptionsPackage.HasntItemExeption;
import exeptionsPackage.WhatsMeaningExeption;
import general.VarPiece;
import general.Weather;
import persi.*;
import persi.Character;
import text.*;
import static general.Weather.*;

public class Story implements VarPiece {
    @Override
    public void description() {
        System.out.println(StoryText.getIntroduction());
    }

    public void varriative1() {
        Weather weather = getWeather();

        if (weather == DANGEROUS) {
            throw new RuntimeException(StoryText.getCatastropheText());
        }

        String weatherText = StoryText.getWeatherText(weather == SUNNY ? "SUNNY" : "RAINY");
        System.out.println(weatherText);
    }

    public void varriative2(Character polic1, Character hero) {
        try {
            boolean foundRightPath = Math.random() < 0.17;

            if (foundRightPath) {
                hero.setReadyOrNot(true);
                int travelTime = Character.getMax(hero, polic1);
                System.out.println(StoryText.getPathFoundText(travelTime));
                return;
            } else {
                throw new WhatsMeaningExeption();
            }
        } catch (WhatsMeaningExeption e) {
            System.out.println(e.getMessage());
        }
    }

    public void varriative3(Character herosFriend, Character hero) {
        PerformingActions actions = new PerformingActions();
        double rand = Math.random();

        if (rand < 0.25) {
            herosFriend.description();
            actions.checkWindow(herosFriend);
        } else if (rand < 0.5) {
            herosFriend.description();
            actions.confession(herosFriend);
        } else if (rand < 0.75) {
            try {
                Item usedCard = hero.useItem("карточка-реверс");
                boolean cardValid = usedCard != null ? hero.getPower() > 50 : false;

                if (cardValid) {
                    actions.card(hero);
                    System.out.println(CourtText.getVerdictText(true, 0));
                    return;
                } else {
                    throw new HasntItemExeption();
                }
            } catch (HasntItemExeption ex) {
                hero.setReadyOrNot(false);
                System.out.println(ex.getMessage());
            }

            System.out.println(CourtText.getVerdictText(false, 14));
        }
    }

    public static void main(String[] args) {
        Neznayka hero = new Neznayka("Незнайка");
        Moskit herosFriend = new Moskit("Москит");
        Drigl polic2 = new Drigl("Дригль");
        Migl polic1 = new Migl("Мигль");
        Vrigl judje = new Vrigl("Вригль");
        Story story = new Story();

        story.description();

        try {
            story.varriative1();
            System.out.println(StoryText.getArrestText());
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        hero.description();
        polic1.description();

        story.varriative2(polic1, hero);

        polic2.description();
        judje.description();

        if (getWeather() == SUNNY) {
            boolean judgeCanHelp = judje.doYes();
            boolean policemanCanHelp = polic2.doYes();

            if (judgeCanHelp || policemanCanHelp) {
                hero.setReadyOrNot(true);

                if (judgeCanHelp) {
                    System.out.println(CourtText.getJudgeFoundFileText());
                } else {
                    System.out.println(CourtText.getPolicemanFoundFileText());
                }
                System.exit(0);
            } else {
                System.out.println(CourtText.getFileNotFoundText());
            }
        } else {
            System.out.println(CourtText.getFileNotFoundText());
        }
        story.varriative3(herosFriend, hero);
    }
}