package controller;

import dao.ProductDAO;
import model.Product;
import view.EditproductsAdmin;
import view.productsforADMIN;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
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
        DefaultTableModel model = new DefaultTableModel(
                new String[]{
                    "S.N",
                    "image",
                    "product name",
                    "Category",
                    "price",
                    "stock",
                    "status",
                    "Describes about products",
                    "popular"
                }, 0) {

            @Override
            public Class<?> getColumnClass(int column) {
                return column == 8 ? Boolean.class : Object.class;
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

        view.setProductTableModel(model);

        model.addTableModelListener(e -> {
            if (e.getType() == javax.swing.event.TableModelEvent.UPDATE
                    && e.getColumn() == 8) {

                int row = e.getFirstRow();

                if (row < 0 || row >= products.size()) {
                    return;
                }

                Product product = products.get(row);

                boolean popular = Boolean.TRUE.equals(
                        model.getValueAt(row, 8)
                );

                boolean updated = productDAO.updatePopularStatus(
                        product.getId(),
                        popular
                );

                if (!updated) {
                    JOptionPane.showMessageDialog(
                            view,
                            "Unable to update Popular status."
                    );

                    model.setValueAt(
                            product.isPopular(),
                            row,
                            8
                    );
                } else {
                    product.setPopular(popular);

                    JOptionPane.showMessageDialog(
                            view,
                            popular
                            ? "Product marked as Popular!"
                            : "Product removed from Popular!"
                    );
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
}