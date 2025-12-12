package exeptionsPackage;

public class HasntItemExeption extends Exception {

    public HasntItemExeption() {
        super("Он залез к себе в карман и попытался найти карточку, но оказалось что карточки к него нет." +
                "\nПосле этого необъяснимого инцидента, его посадили на 14 дней условки.");
    }
    @Override
    public String getMessage() {
        return "<<< " + super.getMessage() + " >>>";
    }
}
