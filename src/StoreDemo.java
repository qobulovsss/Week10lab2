
public class StoreDemo {
    public static void main(String[] args) {
        Printable[] items = {
                new Product("Book", 15.99),
                new TaxableProduct("Laptop", 899.99),
                new DigitalProduct("eBook", 9.99, "https://store.com/download/ebook123"),
                new TaxableProduct("Headphones", 59.99),
                new Product("Pen", 2.49)
        };
        double totalTax = 0.0;
        for (Printable item : items) {
            item.print();
            System.out.println();

            if (item instanceof Taxable) {
                Taxable taxableItem = (Taxable) item;
                totalTax += taxableItem.calculateTax();
            }
        }

        System.out.println("Total Tax Collected: $" + totalTax);
    }
}