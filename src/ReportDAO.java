import java.sql.*;

public class ReportDAO {


    // TOTAL PRODUCTS
    public void totalProducts(){

        try{

            Connection con = DBConnection.getConnection();
            String query = "SELECT COUNT(*) FROM products";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);


            if(rs.next()){

                System.out.println("Total Products: " + rs.getInt(1));

            }

        }
        catch(Exception e){

            System.out.println(e);

        }

    }



    // TOTAL SUPPLIERS
    public void totalSuppliers(){

        try{

            Connection con = DBConnection.getConnection();

            String query = "SELECT COUNT(*) FROM suppliers";


            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);


            if(rs.next()){

                System.out.println("Total Suppliers: " + rs.getInt(1));

            }

        }
        catch(Exception e){

            System.out.println(e);

        }

    }




    // TOTAL PURCHASES
    public void totalPurchases(){

        try{

            Connection con = DBConnection.getConnection();

            String query = "SELECT COUNT(*) FROM purchases";


            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);


            if(rs.next()){

                System.out.println("Total Purchases: " + rs.getInt(1));

            }

        }
        catch(Exception e){

            System.out.println(e);

        }

    }





    // TOTAL SALES
    public void totalSales(){

        try{

            Connection con = DBConnection.getConnection();

            String query = "SELECT COUNT(*) FROM sales";


            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);


            if(rs.next()){

                System.out.println("Total Sales: " + rs.getInt(1));

            }

        }
        catch(Exception e){

            System.out.println(e);

        }

    }





    // CURRENT STOCK

    public void currentStock(){

        try{

            Connection con = DBConnection.getConnection();


            String query =
            "SELECT product_name, quantity FROM products";


            Statement st = con.createStatement();


            ResultSet rs = st.executeQuery(query);



            System.out.println("\nPRODUCT\t\tSTOCK");


            while(rs.next()){


                System.out.println(
                    rs.getString("product_name")
                    + "\t\t"
                    + rs.getInt("quantity")
                );

            }


        }
        catch(Exception e){

            System.out.println(e);

        }

    }

}