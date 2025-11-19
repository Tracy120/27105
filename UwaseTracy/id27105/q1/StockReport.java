package id27105.q1;

import java.util.Scanner;

public final class StockReport extends StockRecord {

    public StockReport(int id, String name, String category, String supplier,
                       String warehouse, int qty, int moved, boolean checked, String status) {
        super(id, name, category, supplier, warehouse, qty, moved, checked, status);
    }

    public String generateReport() {
        return "Product: " + name + " Qty=" + quantity + " Status=" + status + " 27105";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product name:");
        String name = sc.nextLine();

        System.out.println("Enter category:");
        String category = sc.nextLine();

        System.out.println("Enter supplier:");
        String supplier = sc.nextLine();

        System.out.println("Enter warehouse:");
        String warehouse = sc.nextLine();

        System.out.println("Enter quantity:");
        int qty = sc.nextInt();

        sc.nextLine(); // clear buffer

        System.out.println("Enter status:");
        String status = sc.nextLine();

        StockReport report = new StockReport(
                1, name, category, supplier, warehouse, qty,
                0, true, status
        );

        System.out.println(report.generateReport());
    }
}
