package text;

public class CourtText {
    public static String getJudgeFoundFileText() {
        return "Судья открыл папку с именами с преступников и увидел, что Незнайки нет в списках. " +
                "Для него это послужило доказательством того, что виновный на самом деле таковым не являлся.";
    }

    public static String getPolicemanFoundFileText() {
        return """
               Судья посмотрел на свой стол и не нашел папки на нем, но тут \
               Дригль сказал ему, что сегодня он прихватил эту папку с собой.\s
               Вригль открыл папку и увидел, что Незнайки нет в списке, следовательно, он не виновен.
               Незнайка был отпущен в тот же день""";
    }

    public static String getFileNotFoundText() {
        return "Судья и Вригль не нашли папки и судебный процесс начался.";
    }

    public static String getVerdictText(boolean hasCard, int days) {
        if (hasCard) {
            return "Карточка-реверс сработала! Незнайка освобожден!";
        } else {
            return "Итак, Незнайка был посажен в тюрьму на " + days + " дней условки под залог. Конец !!!";
        }
    }
}