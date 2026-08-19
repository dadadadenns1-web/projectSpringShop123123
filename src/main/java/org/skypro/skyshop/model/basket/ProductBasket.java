//Создайте класс ProductBasket в подпакете model.basket с private final полем с мапой товаров и их количеством и двумя методами:
package org.skypro.skyshop.model.basket;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;

//Класс объявлен в пакете model.basket, имеет аннотации @Component и @SessionScope
@SessionScope @Component
public class ProductBasket {

    private final HashMap<UUID, Integer> basket;

    //инициализировано HashMap
    ProductBasket(){
        this.basket = new HashMap<>();
    }

    //Метод добавления продукта в корзину. Он будет принимать UUID id и не будет ничего возвращать.
    //Метод добавления продукта реализован корректно, с увеличением количества или добавлением с 1, использован метод computeIfAbsent
    public void addProduct(UUID id){
        basket.computeIfAbsent(id,k -> 0);
        basket.computeIfPresent(id, (k,v) -> ++v);
    }
    // public void addProduct(UUID id) {basket.compute(id, (k, v) -> v == null? 1: ++v);} Метод, который использовался, до просмотра критериев оценки


    //Метод получения всех продуктов, которые сейчас есть в корзине. Он должен возвращать ту же мапу Map<UUID, Integer>,
    // которая хранится в поле. Чтобы защитить нас от возможных изменений этой мапы, нужно обернуть ее в Collections.unmodifiableMap
    public Map<UUID, Integer> getUnmodifableBasketMap(){
        return Collections.unmodifiableMap(basket);
    }
}
