
package controller;

import dao.ProductDAO;
import model.Product;
import view.productsforADMIN;
import view.AddproductsAdmin;
import view.EditproductsAdmin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.io.File;
import java.util.List;

public class ProductPageController {

    private final productsforADMIN view;
    private final ProductDAO productDAO;

    public ProductPageController(productsforADMIN view) {

        this.view = view;
        this.productDAO = new ProductDAO();

        view.getAddProductButton().addActionListener(e -> openAddProduct());
        view.getEditProductButton().addActionListener(e -> openEditProducts());

        // Delete product when Delete column is clicked
        view.getProductTable().addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                JTable table = view.getProductTable();

                int row = table.rowAtPoint(e.getPoint());
                int column = table.columnAtPoint(e.getPoint());

                if (row >= 0 && column == 8) {

                    int modelRow =
                            table.convertRowIndexToModel(row);

                    int productId = (int)
                            table.getModel().getValueAt(
                                    modelRow, 9);

                    deleteProduct(productId);
                }
            }
        });

        loadProducts();
    }

    public void loadProducts() {

        DefaultTableModel model =
                new DefaultTableModel(
                        new String[]{
                            "S.N",
                            "Image",
                            "Product Name",
                            "Category",
                            "Price",
                            "Stock",
                            "Status",
                            "Description",
                            "Deleted",
                            "Product ID"
                        }, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        List<Product> products = productDAO.getAllProducts();

        int serialNumber = 1;

        for (Product product : products) {

            model.addRow(new Object[]{
                serialNumber++,
                product.getImagePath(),
                product.getProductName(),
                product.getCategory(),
                product.getPrice(),
                product.getStock(),
                product.getStatus(),
                product.getDescription(),
                "Delete",
                product.getId()
            });
        }

        JTable table = view.getProductTable();

        table.setModel(model);
        table.setRowHeight(90);

        // Hide Product ID column
        table.getColumnModel().getColumn(9)
                .setMinWidth(0);

        table.getColumnModel().getColumn(9)
                .setMaxWidth(0);

        table.getColumnModel().getColumn(9)
                .setWidth(0);

        // Display actual product images
        table.getColumnModel().getColumn(1)
                .setCellRenderer(new ImageRenderer());

        // Display Delete as a button
        table.getColumnModel().getColumn(8)
                .setCellRenderer(new DeleteRenderer());
    }

    private void deleteProduct(int productId) {

        int choice = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            boolean deleted =
                    productDAO.deleteProduct(productId);

            if (deleted) {

                JOptionPane.showMessageDialog(
                        view,
                        "Product deleted successfully!"
                );

                loadProducts();

            } else {

                JOptionPane.showMessageDialog(
                        view,
                        "Unable to delete product."
                );
            }
        }
    }

    private void openAddProduct() {

        AddproductsAdmin addPage = new AddproductsAdmin();

        addPage.setLocationRelativeTo(view);
        addPage.setVisible(true);

        view.dispose();
    }

    private void openEditProducts() {

        EditproductsAdmin editPage = new EditproductsAdmin();

        editPage.setLocationRelativeTo(view);
        editPage.setVisible(true);

        view.dispose();
    }

    // Image Renderer
    private class ImageRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            JLabel label = new JLabel();
            label.setHorizontalAlignment(JLabel.CENTER);

            if (value != null && !value.toString().trim().isEmpty()) {

                File file = new File(value.toString());

                if (file.exists()) {

                    ImageIcon original =
                            new ImageIcon(file.getAbsolutePath());

                    Image image = original.getImage()
                            .getScaledInstance(
                                    75, 75, Image.SCALE_SMOOTH);

                    label.setIcon(new ImageIcon(image));
                }
            }

            return label;
        }
    }

    // Delete Button Renderer
    private class DeleteRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            JButton button = new JButton("Delete");

            button.setBackground(new Color(220, 53, 69));
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);

            return button;
        }
    }
}
