package org.skypro.skyshop.model.basket;

import java.util.Collection;
import java.util.List;

public final class UserBasket {
    private final Collection<BasketItem> basketItems;
    private final int total;

    public UserBasket(List<BasketItem> basketItems) {
        this.basketItems = basketItems;
        this.total = basketItems.stream()
                .mapToInt(basketItem -> basketItem.getQuantityOfProducts() * basketItem.getProduct().getPrice())
                .sum();
    }

    public Collection<BasketItem> getBasketItems() {
        return basketItems;
    }
    public int getTotalCost(){
        return total;
    }
}
