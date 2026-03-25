package tn.iteam.dao;

import tn.iteam.model.Product;
import tn.iteam.util.MySQLDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {

    public void save(Product product) throws Exception {
        String sql="insert into produits(REF_PROD, DESIGNATION, PRIX, QUANTITE) values(?,?,?,?)";
        // ? : REF_PROD, ?= DESIGNATION, ?=PRIX, ?=QUANTITE

        try(Connection conn= MySQLDBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql);){

            ps.setString(1, product.getRefProd());
            ps.setString(2, product.getDesignation());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4,product.getQuantity());
            ps.executeUpdate();// INSERT, UPDATE, DELETE

            System.out.println("Product saved Successfully");
        }
    }
    public List<Product> findAll() throws Exception {
        String sql="SELECT * FROM PRODUITS";
        List<Product> products=new ArrayList<>();
        try(Connection conn= MySQLDBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql);){
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Product p = new Product();
                p.setRefProd(rs.getString("REF_PROD"));
                p.setDesignation(rs.getString("DESIGNATION"));
                p.setPrice(rs.getDouble("PRIX"));
                p.setQuantity(rs.getInt("QUANTITE"));
                products.add(p);
            }

            return products;
        }
    }
}
 