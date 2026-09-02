package org.skypro.skyshop.model.basket;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;

@SessionScope @Component
public class ProductBasket {

    private final HashMap<UUID, Integer> basket;

    ProductBasket(){
        this.basket = new HashMap<>();
    }

    public void addProduct(UUID id){
        basket.computeIfAbsent(id,k -> 0);
        basket.computeIfPresent(id, (k,v) -> ++v);
    }


    public Map<UUID, Integer> getUnmodifableBasketMap(){
        return Collections.unmodifiableMap(basket);
    }
}
