import java.sql.*;
import java.util.Scanner;

public class SalesDAO {

    Scanner sc = new Scanner(System.in);


    // ADD SALE
    public void addSale(){

        try{

            Connection con = DBConnection.getConnection();


            System.out.print("Enter Product ID: ");
            int productId = sc.nextInt();


            System.out.print("Enter Quantity Sold: ");
            int quantity = sc.nextInt();



            // Check available stock

            String checkQuery =
            "SELECT quantity FROM products WHERE product_id=?";


            PreparedStatement check =
            con.prepareStatement(checkQuery);


            check.setInt(1, productId);


            ResultSet rs = check.executeQuery();


            if(rs.next()){


                int stock = rs.getInt("quantity");


                if(stock < quantity){

                    System.out.println("Not enough stock!");
                    return;
                }


            }
            else{

                System.out.println("Product not found!");
                return;

            }



            // Insert sale

            String insertQuery =
            "INSERT INTO sales(product_id, quantity) VALUES(?,?)";


            PreparedStatement ps =
            con.prepareStatement(insertQuery);


            ps.setInt(1, productId);
            ps.setInt(2, quantity);


            ps.executeUpdate();



            // Reduce product stock

            String updateQuery =
            "UPDATE products SET quantity = quantity - ? WHERE product_id=?";


            PreparedStatement ps2 =
            con.prepareStatement(updateQuery);


            ps2.setInt(1, quantity);
            ps2.setInt(2, productId);


            ps2.executeUpdate();



            System.out.println("Sale Added Successfully");
            System.out.println("Stock Updated Successfully");


        }
        catch(Exception e){

            System.out.println(e);

        }

    }




    // VIEW SALES

    public void viewSales(){

        try{

            Connection con = DBConnection.getConnection();


            String query = "SELECT * FROM sales";


            Statement st = con.createStatement();


            ResultSet rs = st.executeQuery(query);



            System.out.println("\nID\tPRODUCT ID\tQUANTITY\tDATE");


            while(rs.next()){


                System.out.println(
                    rs.getInt("sale_id")+"\t"+
                    rs.getInt("product_id")+"\t\t"+
                    rs.getInt("quantity")+"\t"+
                    rs.getTimestamp("sale_date")
                );

            }


        }
        catch(Exception e){

            System.out.println(e);

        }

    }

}