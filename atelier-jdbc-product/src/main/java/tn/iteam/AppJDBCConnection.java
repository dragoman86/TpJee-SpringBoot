package tn.iteam;

import tn.iteam.dao.ProductDao;
import tn.iteam.model.Product;

public class AppJDBCConnection {
    static void main(String[] args) throws Exception {
        ProductDao dao = new ProductDao();
        Product p =
                new Product("PRWalid", "Serveur", 1582.500, 10);
        try {
            //dao.save(p);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        dao.findAll().forEach(System.out::println);
    }
}
