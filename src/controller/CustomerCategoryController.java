package controller;

import view.Categoriesforusers;
import view.ProductFeatureNew;

public class CustomerCategoryController {

    private final Categoriesforusers view;

    public CustomerCategoryController(Categoriesforusers view) {

        this.view = view;

        view.getElectronicsButton().addActionListener(
                e -> openCategory("Electronic"));

        view.getFashionButton().addActionListener(
                e -> openCategory("Fashion"));

        view.getGroceriesButton().addActionListener(
                e -> openCategory("Groceries"));

        view.getBooksButton().addActionListener(
                e -> openCategory("Books"));

        view.getSportsButton().addActionListener(
                e -> openCategory("Sports"));

        view.getHomeButton().addActionListener(
                e -> openCategory("Home"));
    }

    private void openCategory(String category) {

        ProductFeatureNew products = new ProductFeatureNew();

        products.setSelectedCategory(category);
        products.setLocationRelativeTo(view);
        products.setVisible(true);

        view.dispose();
    }
}