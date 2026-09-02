package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;

public final class BasketItem {
    private final Product product;
    private final int quantityOfProducts;

    public BasketItem(Product product, Integer integer) {
        this.product = product;
        this.quantityOfProducts = integer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantityOfProducts() {
        return quantityOfProducts;
    }
}
