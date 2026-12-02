package kitchen.model;

public class OnlineCounter extends Counter {
    public OnlineCounter(String[] items, DaySales sales) {
        super("ONLINE ", items, sales);
    }

    @Override
    protected int extraCharge() {
        return 40;
    }
}