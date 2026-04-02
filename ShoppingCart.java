package Project;
import javax.swing.*;
import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<Product> cart;

    public ShoppingCart() {
        cart = new ArrayList<>();
    }

    public void showProducts(ArrayList<Product> products) {
        StringBuilder sb = new StringBuilder("Available Products:\n");
        for (int i = 0; i < products.size(); i++) {
            sb.append(i + 1).append(". ").append(products.get(i).getName())
              .append(" - ").append(products.get(i).getPrice()).append(" THB\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public void addProduct(ArrayList<Product> products) {
        String input = JOptionPane.showInputDialog("Enter product number to add:");
        try {
            int index = Integer.parseInt(input) - 1;
            if (index >= 0 && index < products.size()) {
                cart.add(products.get(index));
                JOptionPane.showMessageDialog(null, "Added " + products.get(index).getName() + " to cart!");
            } else {
                JOptionPane.showMessageDialog(null, "Invalid product number!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter a valid number!");
        }
    }

    public void viewCart() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Your cart is empty.");
            return;
        }
        StringBuilder sb = new StringBuilder("Your Cart:\n");
        int total = 0;
        for (Product p : cart) {
            sb.append(p.getName()).append(" - ").append(p.getPrice()).append(" THB\n");
            total += p.getPrice();
        }
        sb.append("Total: ").append(total).append(" THB");
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public void checkout() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Cart is empty. Cannot checkout.");
            return;
        }
        int total = 0;
        for (Product p : cart) total += p.getPrice();
        JOptionPane.showMessageDialog(null, "Checkout complete. Total payment: " + total + " THB");
        cart.clear();
    }
}
