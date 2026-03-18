package com.example.productsearch.ui;

import com.example.productsearch.model.Product;
import com.example.productsearch.service.ProductService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class ProductView extends VerticalLayout {

    public ProductView(ProductService service) {

        TextField id = new TextField("ID");
        TextField name = new TextField("Name");
        TextField price = new TextField("Price");
        TextField search = new TextField("Search");

        Button addBtn = new Button("Add Product");
        Button updateBtn = new Button("Update Product");

        Grid<Product> grid = new Grid<>(Product.class);
        grid.setColumns("id", "name", "price");


        grid.setItems(service.getAll());


        addBtn.addClickListener(e -> {
            Product p = new Product();
            p.setId(id.getValue());
            p.setName(name.getValue());
            p.setPrice(Integer.parseInt(price.getValue()));

            service.save(p);
            grid.setItems(service.getAll());
        });

        // UPDATE
        updateBtn.addClickListener(e -> {
            Product p = new Product();
            p.setId(id.getValue());
            p.setName(name.getValue());
            p.setPrice(Integer.parseInt(price.getValue()));

            service.update(p);
            grid.setItems(service.getAll());
        });

        // SEARCH
        search.addValueChangeListener(e -> {
            grid.setItems(service.search(e.getValue()));
        });

        // Row select (data fill in fields)
        grid.addItemClickListener(e -> {
            Product p = e.getItem();
            id.setValue(p.getId());
            name.setValue(p.getName());
            price.setValue(String.valueOf(p.getPrice()));
        });

        // DELETE BUTTON COLUMN
        grid.addComponentColumn(product -> {
            Button deleteBtn = new Button("Delete");
            deleteBtn.addClickListener(e -> {
                service.delete(product.getId());
                grid.setItems(service.getAll());
            });
            return deleteBtn;
        });

        add(id, name, price, addBtn, updateBtn, search, grid);
    }
}