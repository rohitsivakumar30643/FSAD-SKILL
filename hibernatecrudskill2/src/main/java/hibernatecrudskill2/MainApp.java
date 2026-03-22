package hibernatecrudskill2;

public class MainApp {
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();

        // 1. Seed Data (Run once)
        dao.insertProduct(new Product("Laptop", "Electronics", 75000, 5));
        dao.insertProduct(new Product("Keyboard", "Electronics", 2000, 10));
        dao.insertProduct(new Product("Mouse", "Accessories", 500, 20));
        dao.insertProduct(new Product("Monitor", "Electronics", 15000, 8));
        dao.insertProduct(new Product("Printer", "Office", 12000, 2));
        dao.insertProduct(new Product("Headset", "Accessories", 3000, 15));

        // 2. Run HQL Tasks
        dao.sortProducts();
        dao.paginate(1); // Page 1
        dao.aggregateOps();
        dao.filterProducts();
    }
}