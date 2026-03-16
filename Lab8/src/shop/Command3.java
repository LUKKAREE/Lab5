package shop;
import java.util.Scanner;
public class Command3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String cname, pname;
        double discount, price, finalPrice;

        System.out.print("Enter your customer name: ");
        cname = input.nextLine();

        System.out.print("Enter your discount percentage: ");
        discount = input.nextDouble();
        input.nextLine();

        System.out.print("Enter an ordered product: ");
        pname = input.nextLine();

        System.out.print("Enter the product price: ");
        price = input.nextDouble();

        Customer c1 = new Customer();
        c1.setName(cname);
        c1.setDiscount(discount);

        Product p1 = new Product();
        p1.setName(pname);
        p1.setPrice(price);

        Order o1 = new Order();
        o1.setCustomer(c1);
        o1.setProduct(p1);

        finalPrice = o1.getProduct().getPrice() -
                (o1.getProduct().getPrice() * o1.getCustomer().getDiscount() / 100);

        System.out.printf("%s orders %s with price %.2f Baht.",
                o1.getCustomer().getName(),
                o1.getProduct().getName(),
                finalPrice);
    }
}
