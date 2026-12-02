package kitchen.model;

public class ItemUnavailableException extends Exception {
    public ItemUnavailableException(String item) {
        super(item + "IS NOT AVAILABLE IN MENU");
    }
}