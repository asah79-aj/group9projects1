
package controller;

import dao.ProductDAO;
import model.Product;
import view.EditproductsAdmin;
import view.productsforADMIN;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.io.File;
import java.util.List;

public class EditProductsController {

    private final EditproductsAdmin view;
    private final ProductDAO productDAO;

    public EditProductsController(EditproductsAdmin view) {

        this.view = view;
        this.productDAO = new ProductDAO();

        view.getBackButton().addActionListener(e -> goBack());

        loadProducts();
    }

    private void loadProducts() {

        DefaultTableModel model =
                new DefaultTableModel(
                        new String[]{
                            "S.N", "image", "product name",
                            "Category", "price", "stock",
                            "status", "Describes about products",
                            "popular"
                        }, 0) {

            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 8) {
                    return Boolean.class;
                }
                return Object.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 8;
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
                product.isPopular()
            });
        }

        JTable table = view.getProductTable();
        table.setModel(model);
        table.setRowHeight(80);

        table.getColumnModel()
                .getColumn(1)
                .setCellRenderer(new ImageRenderer());

        // Save Popular checkbox changes automatically
        model.addTableModelListener(e -> {

            if (e.getType() == javax.swing.event.TableModelEvent.UPDATE
                    && e.getColumn() == 8) {

                int row = e.getFirstRow();

                if (row >= 0 && row < products.size()) {

                    Product product = products.get(row);

                    boolean popular =
                            Boolean.TRUE.equals(model.getValueAt(row, 8));

                    boolean updated = productDAO.updatePopularStatus(
                            product.getId(), popular);

                    if (!updated) {
                        JOptionPane.showMessageDialog(
                                view,
                                "Unable to update Popular status.");

                        model.setValueAt(
                                product.isPopular(), row, 8);
                    } else {
                        product.setPopular(popular);

                        JOptionPane.showMessageDialog(
                                view,
                                popular
                                ? "Product marked as Popular!"
                                : "Product removed from Popular!");
                    }
                }
            }
        });
    }

    private void goBack() {

        productsforADMIN productPage = new productsforADMIN();
        productPage.setLocationRelativeTo(null);
        productPage.setVisible(true);

        view.dispose();
    }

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

                    Image image = original.getImage().getScaledInstance(
                            65, 65, Image.SCALE_SMOOTH);

                    label.setIcon(new ImageIcon(image));
                }
            }

            return label;
        }
    }
}
