import java.util.*;
class Product {
    String name;
    double price;
    int qty;
    Product(String name, double price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
    public String toString() {
        return name + " " + price + " " + qty;
    }
}
public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();
        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Update 4.Display 5.Total 6.Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Name Price Quantity: ");
                cart.add(new Product(sc.next(), sc.nextDouble(), sc.nextInt()));
            }
            else if (ch == 2 || ch == 3) {
                System.out.print("Enter product name: ");
                String name = sc.next();
                boolean found = false;
                for (int i = 0; i < cart.size(); i++) {
                    Product p = cart.get(i);
                    if (p.name.equalsIgnoreCase(name)) {
                        found = true;
                        if (ch == 2)
                            cart.remove(i);
                        else {
                            System.out.print("New Quantity: ");
                            p.qty = sc.nextInt();
                        }
                        break;
                    }
                }
                if (!found) System.out.println("Product Not Found");
            }
            else if (ch == 4) {
                for (Product p : cart)
                    System.out.println(p);
            }
            else if (ch == 5) {
                double total = 0;
                for (Product p : cart)
                    total += p.price * p.qty;
                System.out.println("Total = " + total);
            }
            else if (ch == 6) {
                break;
            }
        }
    }
}
