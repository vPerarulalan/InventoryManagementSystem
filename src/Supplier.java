public class Supplier {

    private int supplierId;
    private String supplierName;
    private String contact;
    private String address;

    // Default Constructor
    public Supplier() {
    }

    // Parameterized Constructor
    public Supplier(int supplierId, String supplierName, String contact, String address) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.contact = contact;
        this.address = address;
    }

    // Getters
    public int getSupplierId() {
        return supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getContact() {
        return contact;
    }

    public String getAddress() {
        return address;
    }

    // Setters
    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}