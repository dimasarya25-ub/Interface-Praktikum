public class Employee implements Payable{
    public String name;
    public int registrationNumber, salaryPerMonth;
    public Invoice[] invoices;
    
    public Employee(int registrationNumber, String name, int salaryPerMonth, Invoice[] invoices) {
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;
    }

    public double getPayableAmount(){
        double total = 0; 

        for (Invoice invoice : invoices) {
        total += invoice.getPayableAmount();
        }
        return total;
    }

    public void display(){
        System.out.println("Nama: " + name + "\nGaji awal: " + salaryPerMonth);
        System.out.println("Aktivitas belanja: ");
        for (Invoice inv : invoices) {
            inv.display();
        }
        System.out.println("Gaji bersih: " + salaryPerMonth + "-" + getPayableAmount() + " = " + (salaryPerMonth-getPayableAmount()) + "\n");
    }
}