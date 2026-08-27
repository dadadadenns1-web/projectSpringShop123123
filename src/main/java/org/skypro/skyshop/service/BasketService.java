package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BasketService {

    private final ProductBasket productBasket;
    private final StorageService storageService;

    @Autowired
    BasketService(ProductBasket productBasket, StorageService storageService){
        this.productBasket = productBasket;
        this.storageService = storageService;
    }
//Во всех местах, где используется метод getProductById класса StorageService, вместо IllegalArgumentException нужно выкидывать новое исключение — NoSuchProductException
    public void putProductIntoBasketById (UUID id) {
        storageService.getProductById(id).orElseThrow(NoSuchProductException::new);
        productBasket.addProduct(id);
    }

    public UserBasket getUserBasket(){
        return new UserBasket(productBasket.getUnmodifableBasketMap()
                .entrySet()
                .stream()
                .map(uuidIntegerEntry -> new BasketItem(
                                storageService.getProductById(uuidIntegerEntry.getKey()).orElseThrow(NoSuchProductException::new)//Продукт
                                ,uuidIntegerEntry.getValue()))//Количество
                .toList());
    }
}
