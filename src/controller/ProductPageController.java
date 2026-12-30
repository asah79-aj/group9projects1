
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
        loadProducts();
    }

    public void loadProducts() {

        DefaultTableModel model =
                (DefaultTableModel) view.getProductTable().getModel();

        model.setRowCount(0);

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
                product.getDescription()
            });
        }

        // Display actual images in the Image column
        view.getProductTable().setRowHeight(90);

        view.getProductTable().getColumnModel()
                .getColumn(1).setCellRenderer(new ImageRenderer());
    }

    private void openAddProduct() {

        AddproductsAdmin addPage = new AddproductsAdmin();

        addPage.setLocationRelativeTo(view);
        addPage.setVisible(true);

        view.dispose();
    }

    // IMAGE RENDERER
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

                    ImageIcon original = new ImageIcon(file.getAbsolutePath());

                    Image image = original.getImage().getScaledInstance(
                            75, 75, Image.SCALE_SMOOTH);

                    label.setIcon(new ImageIcon(image));
                }
            }

            return label;
        }
    }
    private void openEditProducts() {

    EditproductsAdmin editPage = new EditproductsAdmin();

    editPage.setLocationRelativeTo(view);
    editPage.setVisible(true);

    view.dispose();
}
}
