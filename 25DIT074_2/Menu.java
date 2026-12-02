package kitchen.model;

public final class Menu {
    private Menu() {
    }

    public static int price(String item) throws ItemUnavailableException {
        switch (item) {
            case "PIZZA":
                return 300;
            case "PASTA":
                return 250;
            case "SOUP":
                return 150;
            default:
                throw new ItemUnavailableException(item);
        }
    }
}