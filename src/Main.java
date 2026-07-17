import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        LoginDAO loginDAO = new LoginDAO();


    boolean status = loginDAO.login();


    if(!status){

        System.out.println("Access Denied!");
        System.exit(0);

    }

        while (true) {

            System.out.println("\n======================================");
            System.out.println("     INVENTORY MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Product Management");
            System.out.println("2. Supplier Management");
            System.out.println("3. Purchase Management");
            System.out.println("4. Sales Management");
System.out.println("5. Reports");
System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();


            switch(choice) {

                case 1:
                    productMenu();
                    break;

                case 2:
                    supplierMenu();
                    break;
                case 3:
                    purchaseMenu();
                    break;

                case 4:
    salesMenu();
    break;

    case 5:
    reportMenu();
    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }



   static void productMenu() {

    ProductDAO productDAO = new ProductDAO();

    while (true) {

        System.out.println("\n========== PRODUCT MENU ==========");
        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Search Product");
        System.out.println("6. Back");

        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        switch(choice) {

            case 1:
                productDAO.addProduct();
                break;

            case 2:
                productDAO.viewProducts();
                break;

            case 3:
                productDAO.updateProduct();
                break;

            case 4:
                productDAO.deleteProduct();
                break;

            case 5:
                productDAO.searchProduct();
                break;

            case 6:
                return;

            default:
                System.out.println("Invalid Choice");
        }
    }
}



    static void supplierMenu(){

        SupplierDAO supplierDAO = new SupplierDAO();


        while(true){

            System.out.println("\n========== SUPPLIER MENU ==========");

            System.out.println("1. Add Supplier");
            System.out.println("2. View Suppliers");
            System.out.println("3. Update Supplier");
            System.out.println("4. Delete Supplier");
            System.out.println("5. Back");


            System.out.print("Enter Choice: ");

            int choice=sc.nextInt();


            switch(choice){

                case 1:
                    supplierDAO.addSupplier();
                    break;


                case 2:
                    supplierDAO.viewSuppliers();
                    break;


                case 3:
                    supplierDAO.updateSupplier();
                    break;


                case 4:
                    supplierDAO.deleteSupplier();
                    break;

                    case 5:
    reportMenu();
    break;

case 6:
    System.exit(0);
    break;


                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    static void purchaseMenu(){

    PurchaseDAO purchaseDAO = new PurchaseDAO();


    while(true){

        System.out.println("\n========== PURCHASE MENU ==========");

        System.out.println("1. Add Purchase");
        System.out.println("2. View Purchases");
        System.out.println("3. Back");


        System.out.print("Enter Choice: ");

        int choice=sc.nextInt();


        switch(choice){

            case 1:
                purchaseDAO.addPurchase();
                break;


            case 2:
                purchaseDAO.viewPurchases();
                break;


            case 3:
                return;

            


            default:
                System.out.println("Invalid Choice");
        }
    }
}
static void salesMenu(){

    SalesDAO salesDAO = new SalesDAO();


    while(true){

        System.out.println("\n========== SALES MENU ==========");

        System.out.println("1. Add Sale");
        System.out.println("2. View Sales");
        System.out.println("3. Back");


        System.out.print("Enter Choice: ");

        int choice=sc.nextInt();


        switch(choice){

            case 1:
                salesDAO.addSale();
                break;


            case 2:
                salesDAO.viewSales();
                break;


            case 3:
                return;


            default:
                System.out.println("Invalid Choice");
        }
    }
}

static void reportMenu(){

    ReportDAO reportDAO = new ReportDAO();


    while(true){

        System.out.println("\n========== REPORTS MENU ==========");

        System.out.println("1. View Total Products");
        System.out.println("2. View Total Suppliers");
        System.out.println("3. View Total Purchases");
        System.out.println("4. View Total Sales");
        System.out.println("5. View Current Stock");
        System.out.println("6. Back");


        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();


        switch(choice){

            case 1:
                reportDAO.totalProducts();
                break;


            case 2:
                reportDAO.totalSuppliers();
                break;


            case 3:
                reportDAO.totalPurchases();
                break;


            case 4:
                reportDAO.totalSales();
                break;


            case 5:
                reportDAO.currentStock();
                break;


            case 6:
                return;


            default:
                System.out.println("Invalid Choice");
        }
    }
}
}