import java.sql.*;
import java.util.Scanner;

public class SupplierDAO {

    Scanner sc = new Scanner(System.in);


    // ADD SUPPLIER
    public void addSupplier() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Supplier Name: ");
            String name = sc.next();

            System.out.print("Enter Contact Number: ");
            String contact = sc.next();

            sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();


            String query = "INSERT INTO suppliers(supplier_name, contact, address) VALUES(?,?,?)";


            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, contact);
            ps.setString(3, address);


            ps.executeUpdate();

            System.out.println("Supplier Added Successfully");


        } catch(Exception e) {

            System.out.println(e);

        }
    }




    // VIEW SUPPLIERS
    public void viewSuppliers() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM suppliers";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);


            System.out.println("\nID\tNAME\tCONTACT\tADDRESS");


            while(rs.next()) {

                System.out.println(
                    rs.getInt("supplier_id") + "\t" +
                    rs.getString("supplier_name") + "\t" +
                    rs.getString("contact") + "\t" +
                    rs.getString("address")
                );

            }


        } catch(Exception e) {

            System.out.println(e);

        }
    }




    // UPDATE SUPPLIER
   public void updateSupplier() {

    try {

        Connection con = DBConnection.getConnection();

        System.out.print("Enter Supplier ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter New Supplier Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Contact: ");
        String contact = sc.nextLine();

        System.out.print("Enter New Address: ");
        String address = sc.nextLine();


        String query = 
        "UPDATE suppliers SET supplier_name=?, contact=?, address=? WHERE supplier_id=?";


        PreparedStatement ps = con.prepareStatement(query);


        ps.setString(1, name);
        ps.setString(2, contact);
        ps.setString(3, address);
        ps.setInt(4, id);


        ps.executeUpdate();


        System.out.println("Supplier Updated Successfully");


    } catch(Exception e) {

        System.out.println(e);

    }
}



    // DELETE SUPPLIER
    public void deleteSupplier() {

        try {

            Connection con = DBConnection.getConnection();


            System.out.print("Enter Supplier ID: ");
            int id = sc.nextInt();


            String query =
            "DELETE FROM suppliers WHERE supplier_id=?";


            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);


            ps.executeUpdate();


            System.out.println("Supplier Deleted Successfully");


        } catch(Exception e) {

            System.out.println(e);

        }

    }

}