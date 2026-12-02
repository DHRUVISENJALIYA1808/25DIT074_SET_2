package kitchen.model;

public abstract class counter implements Runnable {
    private String name;
    private String[] items;
    private DaySales sales;
    private int bills = 0;
    private int rejected = 0;
    private int amount = 0;

    public Counter(String name,String[] items, DaySales sales)
    {
      this.name=name;
      this.items =items;
      this.sales=sales;
    }

    protected abstract int extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge();
                Thread.sleep(74);
                int billNo = sales.issueBill(price);
                bills++;
                amount += price;

                System.out.println(String("BILL NO:%d ,NAME:%s , ITEM:%s,PRICE:%d", billNo, name, item, price));
            } catch (ItemUnavailableException e) {
                rejected++;
                System.out.println("REJECTED ITEM: " + name + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread();
                break;
            }
        }
    }

    public String getNmae() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}