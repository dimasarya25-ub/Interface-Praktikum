public class Interface {
    public static void main(String[] args) {

        Invoice[] invoices1 = {new Invoice("Sabun", 2, 5000), new Invoice("Beras", 1, 12000)};
        Invoice[] invoices2 = {new Invoice("Bolpoin", 10, 2000), new Invoice("Tepung", 1, 7000)};
 
        Payable[] list = {new Employee(1, "Dimas", 2000000, invoices1), new Employee(2, "Arya", 50000, invoices2)};

        for (Payable p : list) {
            p.display();
        }
    }
}