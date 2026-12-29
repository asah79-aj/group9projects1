
package controller;

import dao.ProductDAO;
import model.Product;
import view.AddproductsAdmin;
import view.productsforADMIN;

import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Image;
import java.io.File;

public class AddProductController {

    private final AddproductsAdmin view;
    private final ProductDAO productDAO;

    public AddProductController(AddproductsAdmin view) {

        this.view = view;
        this.productDAO = new ProductDAO();

        view.getSaveButton().addActionListener(e -> saveProduct());

        view.getBackButton().addActionListener(e -> goBack());

        view.getChoosePhotoButton().addActionListener(e -> choosePhoto());
    }

    // CHOOSE PRODUCT PHOTO
    private void choosePhoto() {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Select Product Image");

        chooser.setFileFilter(
                new FileNameExtensionFilter(
                        "Image Files", "jpg", "jpeg", "png"
                )
        );

        int result = chooser.showOpenDialog(view);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            view.setImagePath(file.getAbsolutePath());

            ImageIcon icon = new ImageIcon(file.getAbsolutePath());

            Image image = icon.getImage().getScaledInstance(
                    150, 150, Image.SCALE_SMOOTH
            );

            JLabel preview = new JLabel(new ImageIcon(image));

            view.getImagePanel().removeAll();
            view.getImagePanel().setLayout(
                    new java.awt.BorderLayout()
            );

            view.getImagePanel().add(
                    preview,
                    java.awt.BorderLayout.CENTER
            );

            view.getImagePanel().revalidate();
            view.getImagePanel().repaint();

            JOptionPane.showMessageDialog(
                    view,
                    "Photo selected successfully!"
            );
        }
    }

    // SAVE PRODUCT
    private void saveProduct() {

        try {

            String name = view.getProductName().getText().trim();

            String description = view.getDescription().getText().trim();

            String category = view.getCategoryComboBox()
                    .getSelectedItem().toString();

            String imagePath = view.getImagePath();

            if (name.isEmpty()
                    || name.equals("Products name")
                    || description.isEmpty()
                    || imagePath.isEmpty()) {

                JOptionPane.showMessageDialog(
                        view,
                        "Please fill in all fields and select a product photo."
                );
                return;
            }

            double price = Double.parseDouble(
                    view.getPrice().getText().trim()
            );

            int stock = Integer.parseInt(
                    view.getStock().getText().trim()
            );

            if (!Double.isFinite(price) || price <= 0 || stock < 0) {

                JOptionPane.showMessageDialog(
                        view,
                        "Price must be greater than 0 and stock cannot be negative."
                );
                return;
            }

            Product product = new Product(
                    name,
                    description,
                    category,
                    price,
                    imagePath,
                    stock
            );

            boolean saved = productDAO.addProduct(product);

            if (saved) {

                JOptionPane.showMessageDialog(
                        view,
                        "Product added successfully!"
                );

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        view,
                        "Unable to save product. Please try again."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid price and stock number."
            );
        }
    }

    // CLEAR FIELDS
    private void clearFields() {

        view.getProductName().setText("");
        view.getDescription().setText("");
        view.getPrice().setText("");
        view.getStock().setText("");

        view.setImagePath("");

        view.getCategoryComboBox().setSelectedIndex(0);

        view.getImagePanel().removeAll();
        view.getImagePanel().revalidate();
        view.getImagePanel().repaint();
    }

    // BACK BUTTON
    private void goBack() {

        new productsforADMIN().setVisible(true);

        view.dispose();
    }
}
