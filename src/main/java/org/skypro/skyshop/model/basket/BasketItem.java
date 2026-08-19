package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;

//BasketItem — немодифицируемый класс с двумя полями — Product и его количество(int).
public final class BasketItem {
    private final Product product;
    private final int quantityOfProducts;

    public BasketItem(Product product, Integer integer) {
        this.product = product;
        this.quantityOfProducts = integer;
    }

    //Геттеры для отображения продукта и количества в корзине, отсутствуют сеттеры
    public Product getProduct() {
        return product;
    }

    public int getQuantityOfProducts() {
        return quantityOfProducts;
    }
}
