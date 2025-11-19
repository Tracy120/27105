package id27105.q1;

public class Supplier extends Category {
    protected String supplierName;

    public Supplier(int id, String name, String category, String supplierName) {
        super(id, name, category);
        this.supplierName = supplierName;
    }
}
