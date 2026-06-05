package twentyfive.spring.oop.group1.finalProject.conceptThree;

public class Main {
    //Use try catch finally print stackTrace input mismatch exception
    public static void main(String[] args) {
        StockMarket market = new StockMarket();
        market.loadData();
        System.out.println("=============WELCOME===============");
        System.out.println("======Stock Portfolio Tracker======");
        market.mainMenu();
        market.saveData();

    }
}
