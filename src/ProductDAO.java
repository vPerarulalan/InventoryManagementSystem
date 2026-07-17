import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ProductDAO {

    Scanner sc = new Scanner(System.in);

    // Add Product
    public void addProduct() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Supplier ID: ");
            int supplierId = sc.nextInt();

            String sql = "INSERT INTO products(product_name,category,quantity,price,supplier_id) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, category);
            ps.setInt(3, quantity);
            ps.setDouble(4, price);
            ps.setInt(5, supplierId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Added Successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // View Products
    public void viewProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n---------------- PRODUCT LIST ----------------");

            while (rs.next()) {

                System.out.println("ID : " + rs.getInt("product_id"));
                System.out.println("Name : " + rs.getString("product_name"));
                System.out.println("Category : " + rs.getString("category"));
                System.out.println("Quantity : " + rs.getInt("quantity"));
                System.out.println("Price : " + rs.getDouble("price"));
                System.out.println("Supplier ID : " + rs.getInt("supplier_id"));
                System.out.println("---------------------------------------------");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Product
    public void deleteProduct() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully.");
            } else {
                System.out.println("Product Not Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Update Product
    public void updateProduct() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Category: ");
            String category = sc.nextLine();

            System.out.print("Enter New Quantity: ");
            int quantity = sc.nextInt();

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            String sql = "UPDATE products SET product_name=?,category=?,quantity=?,price=? WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, category);
            ps.setInt(3, quantity);
            ps.setDouble(4, price);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Updated Successfully.");
            } else {
                System.out.println("Product Not Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Search Product
    public void searchProduct() {

        try {

            Connection con = DBConnection.getConnection();

            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            String sql = "SELECT * FROM products WHERE product_name LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("\nID : " + rs.getInt("product_id"));
                System.out.println("Name : " + rs.getString("product_name"));
                System.out.println("Category : " + rs.getString("category"));
                System.out.println("Quantity : " + rs.getInt("quantity"));
                System.out.println("Price : " + rs.getDouble("price"));
                System.out.println("Supplier ID : " + rs.getInt("supplier_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}