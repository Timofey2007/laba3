package persi;

public record Item(String name){
    @Override
    public String toString() {
        return String.format("%s", name);
    }

    // Статические константы для стандартных предметов
    public static final Item PISTOL = new Item("пистолет");
    public static final Item FOLDER = new Item("папка с именами");
    public static final Item CARD = new Item("карточка-реверс");
}
