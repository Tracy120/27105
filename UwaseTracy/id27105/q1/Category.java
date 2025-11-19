package id27105.q1;

public class Category extends Product {
    protected String category;

    public Category(int id, String name, String category) {
        super(id, name);
        this.category = category;
    }
}
