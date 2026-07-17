import java.sql.*;
import java.util.Scanner;

public class PurchaseDAO {

    Scanner sc = new Scanner(System.in);


    // ADD PURCHASE
    public void addPurchase(){

        try{

            Connection con = DBConnection.getConnection();


            System.out.print("Enter Product ID: ");
            int productId = sc.nextInt();


            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();



            // Insert purchase record

            String insertQuery =
            "INSERT INTO purchases(product_id, quantity) VALUES(?,?)";


            PreparedStatement ps = con.prepareStatement(insertQuery);


            ps.setInt(1, productId);
            ps.setInt(2, quantity);


            ps.executeUpdate();



            // Increase product stock

            String updateQuery =
            "UPDATE products SET quantity = quantity + ? WHERE product_id=?";


            PreparedStatement ps2 = con.prepareStatement(updateQuery);


            ps2.setInt(1, quantity);
            ps2.setInt(2, productId);


            ps2.executeUpdate();



            System.out.println("Purchase Added Successfully");
            System.out.println("Product Stock Updated Successfully");


        }
        catch(Exception e){

            System.out.println(e);

        }

    }




    // VIEW PURCHASES

    public void viewPurchases(){

        try{

            Connection con = DBConnection.getConnection();


            String query="SELECT * FROM purchases";


            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);


            System.out.println("\nID\tPRODUCT ID\tQUANTITY\tDATE");


            while(rs.next()){


                System.out.println(
                    rs.getInt("purchase_id")+"\t"+
                    rs.getInt("product_id")+"\t\t"+
                    rs.getInt("quantity")+"\t"+
                    rs.getTimestamp("purchase_date")
                );

            }


        }
        catch(Exception e){

            System.out.println(e);

        }

    }

}