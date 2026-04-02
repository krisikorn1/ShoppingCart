package Project;
import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Shampoo", 120));
        products.add(new Product("Soap", 40));
        products.add(new Product("Toothpaste", 60));

        ShoppingCart cart = new ShoppingCart();

        String[] options = {"Show Products", "Add to Cart", "View Cart", "Checkout", "Exit"};

        while (true) {
            int choice = JOptionPane.showOptionDialog(null, "Choose an option", "Shopping System",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            switch (choice) {
                case 0:
                    cart.showProducts(products);
                    break;
                case 1:
                    cart.addProduct(products);
                    break;
                case 2:
                    cart.viewCart();
                    break;
                case 3:
                    cart.checkout();
                    break;
                default:
                    System.exit(0);
            }
        }
    }
}
