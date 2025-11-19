package id27105.q1;

public class Product extends Entity {
    protected String name;

    public Product(int id, String name) {
        super(id);
        this.name = name;
    }
}
