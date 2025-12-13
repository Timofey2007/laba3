package text;


import general.Weather;

import static general.Weather.*;

public class StoryText {
    public static String getIntroduction() {
        return "О дивный новый мир, сколь он прекрасен. \nБыл день.";
    }

    public static String getArrestText() {
        return "Мигль арестовал Незнайку по подозрению в краже. Путь свой они держали в город Z.";
    }

    public static String getPathFoundText(int travelTime) {
        return "По пути они случайно наткнулись не на тот указатель. " +
                "В итоге они по чистой случайности попали в город Y спустя " + travelTime +
                "\nчасов. Мигль уже собирался возвращаться, но заметил, как Незнайка " +
                "помогал всем окружающим, включая самого Мигля. \nНемного пошевелив извилинами полицейский " +
                "решил отпустить нашего героя на свободу.";
    }

    public static String getWeatherText(Weather weatherType) {
        switch (weatherType) {
            case SUNNY: return "Был яркий солнечный день.";
            case RAINY: return "Небо было застлано облаками и все были не в духе";
            default: return "";
        }
    }

    public static String getCatastropheText() {
        return "В небе на мгновение появилось что-то большое. " +
                "После яркого свечения в глазах у героев история закончилась.";
    }
}