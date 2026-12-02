
//=========restaurant billing counter==============
//main file
import kitchen.model.*;

public class Main {
    public static void main(String[] args) {
        DaySales sales = new DaySales();
        String[] dineInItems = { "PIZZA", "SOUP", "PASTA", "SUSHI" };
        String[] onlineItems = { "PASTA", "SOUP", "BURGER", "PIZZA" };
        Counter[] counter = {
                new DineInCounter(dineInItems, sales),
                new OnlineCounter(onlineItems, sales),
        };
        Thread[] threads = new Thread[counter.length];
        for (int i = 0; i < counter.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("DAY SUMMARY");
        int totalRejected = 0;
        for (Counter c : counters) {
            System.out.println(c.getName() + " : " + c.getBills() + " BILL/S : " + c.getRejected()
                    + " REJECTED ,TOTAL : " + c.getAmount());
            totalRejected += c.getRejected();
        }
        System.out.println("TOTAL BILLS: " + sales.getBillCount());
        System.out.println("REJECTED: " + totalRejected);
        System.out.println("DAY TOTAL: " + sales.getTotal());

    }
}
