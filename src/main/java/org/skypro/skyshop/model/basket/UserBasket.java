package org.skypro.skyshop.model.basket;
//UserBasket — класс, представляющий корзину для пользователя. Этот класс должен содержать список из BasketItem, а также дополнительное поле total — общую стоимость корзины.
// Класс также должен быть немодифицируемым, а его конструктор должен принимать в себя только список BasketItem.

import java.util.Collection;
import java.util.List;

public final class UserBasket {
    private final Collection<BasketItem> basketItems;
    private final int total;

    //Конструктор принимает List<BasketItem>
    public UserBasket(List<BasketItem> basketItems) {
        this.basketItems = basketItems;
        //Для подсчета общей стоимости используйте формулу: стоимость продукта × количество + стоимость продукта × количество и так далее.
        // Попробуйте посчитать поле total с помощью StreamAPI.
        this.total = basketItems.stream()
                //total вычисляется через items.stream().mapToInt(...).sum()
                .mapToInt(basketItem -> basketItem.getQuantityOfProducts() * basketItem.getProduct().getPrice())
                .sum();
    }

    //Геттеры для отображения корзины и цены, отсутствуют сеттеры
    public Collection<BasketItem> getBasketItems() {
        return basketItems;
    }
    public int getTotalCost(){
        return total;
    }
}
