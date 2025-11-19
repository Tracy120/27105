package id27105.q1;

public class Warehouse extends Supplier {
    protected String warehouseName;

    public Warehouse(int id, String name, String category, String supplierName, String warehouseName) {
        super(id, name, category, supplierName);
        this.warehouseName = warehouseName;
    }
}
