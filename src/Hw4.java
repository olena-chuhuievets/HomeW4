public class Hw4 {

    public static void main(String[] args) {

        // Product 1
        String product1 = "smartphone";
        int days1 = 5;
        double totalSales1 = 12153.41;
        double salesPerDay1 = totalSales1 / days1;

        // Product 2
        String product2 = "laptop";
        int days2 = 7;
        double totalSales2 = 10486.85;
        double salesPerDay2 = totalSales2 / days2;

        System.out.printf(
                "Product No 1: %s,total sales for %d days is EUR %.2f,sales by day is EUR %.2f.%n",
                product1, days1, totalSales1, salesPerDay1);

        System.out.printf(
                "Product No 2: %s,total sales for %d days is EUR %.2f,sales by day is EUR %.2f.",
                product2, days2, totalSales2, salesPerDay2);
    }
}

