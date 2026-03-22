package hibernatecrudskill2;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class ProductDAO {

    // --- Original CRUD ---
    public void insertProduct(Product p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(p);
        tx.commit();
        session.close();
    }

    // --- Skill 3: HQL Advanced Operations ---

    // Sorting (Task 3 & 4)
    public void sortProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        System.out.println("--- Price Ascending ---");
        session.createQuery("FROM Product ORDER BY price ASC", Product.class).list().forEach(p -> System.out.println(p.getName() + ": " + p.getPrice()));
        
        System.out.println("--- Quantity Descending ---");
        session.createQuery("FROM Product ORDER BY quantity DESC", Product.class).list().forEach(p -> System.out.println(p.getName() + ": " + p.getQuantity()));
        session.close();
    }

    // Pagination (Task 5)
    public void paginate(int page) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        int pageSize = 3;
        List<Product> list = session.createQuery("FROM Product", Product.class)
                                    .setFirstResult((page - 1) * pageSize)
                                    .setMaxResults(pageSize)
                                    .list();
        list.forEach(p -> System.out.println(p.getName()));
        session.close();
    }

    // Aggregates & Group By (Task 6 & 7)
    public void aggregateOps() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        long count = (long) session.createQuery("SELECT count(p) FROM Product p").uniqueResult();
        Object[] minMax = (Object[]) session.createQuery("SELECT min(price), max(price) FROM Product p").uniqueResult();
        
        System.out.println("Total Products: " + count);
        System.out.println("Min Price: " + minMax[0] + " | Max Price: " + minMax[1]);

        List<Object[]> groups = session.createQuery("SELECT description, count(p) FROM Product p GROUP BY description").list();
        session.close();
    }

    // Filters & Like (Task 8 & 9)
    public void filterProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.createQuery("FROM Product WHERE price BETWEEN 1000 AND 5000", Product.class).list();
        session.createQuery("FROM Product WHERE name LIKE 'L%'", Product.class).list(); // Starts with L
        session.close();
    }
}