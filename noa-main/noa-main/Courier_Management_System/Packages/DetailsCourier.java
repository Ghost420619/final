package Packages;

import javax.swing.*;
import java.awt.*;

public class DetailsCourier extends Registration {

    private String selectedProduct; // ✅ Added to store chosen product

    public String getSelectedProduct() {
        return selectedProduct;
    }

    public void details1() {
        // Frame setup
        JFrame frame = new JFrame("Courier Details");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setLayout(new BorderLayout());

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 5, 5));
        panel.setBackground(Color.BLACK);

        // Product selection
        JLabel labelProduct = new JLabel("Select the type of product you want to courier:");
        labelProduct.setForeground(Color.GREEN);
        labelProduct.setFont(new Font("Courier", Font.BOLD, 14));
        labelProduct.setHorizontalAlignment(SwingConstants.CENTER);

        String[] products = {"Medicine", "Cosmetics", "Electronic Device", "Garments Product", "Furniture Product", "Book Materials", "Others"};
        JComboBox<String> productBox = new JComboBox<>(products);
        productBox.setBackground(Color.BLACK);
        productBox.setForeground(Color.GREEN);
        productBox.setFont(new Font("Courier", Font.PLAIN, 14));

        // Submit button
        JButton submitButton = new JButton("Submit");
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.GREEN);
        submitButton.setFocusPainted(false);
        submitButton.setFont(new Font("Courier", Font.BOLD, 14));

        submitButton.addActionListener(e -> {
            String productType = (String) productBox.getSelectedItem();

            // If user selects "Others"
            if (productType.equals("Others")) {
                productType = JOptionPane.showInputDialog(
                        frame,
                        "Enter the name of the product:",
                        "Custom Product",
                        JOptionPane.PLAIN_MESSAGE
                );

                // If user cancels or leaves empty
                if (productType == null || productType.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Product name cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // ✅ Store selected product
            selectedProduct = productType;

            JOptionPane.showMessageDialog(
                    frame,
                    "You have selected: " + productType,
                    "Confirmation",
                    JOptionPane.INFORMATION_MESSAGE
            );

            frame.dispose();
        });

        // Add components
        panel.add(labelProduct);
        panel.add(productBox);
        panel.add(submitButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
