//Создайте класс BasketService в пакете service
package org.skypro.skyshop.service;

import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

//Класс помечен аннотацией @Service
@Service
public class BasketService {

    //В этом классе нам нужны два private final поля

    //Одно поле будет содержать наш компонент корзины
    private final ProductBasket productBasket;
    //второе — StorageService.
    private final StorageService storageService;

    //Эти поля нужно инициализировать через конструктор, как обычно, используя constructor injection.
    //внедрение через конструктор с @Autowired
    @Autowired
    BasketService(ProductBasket productBasket, StorageService storageService){
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    //Класс сервиса должен содержать два метода:
    //Метод добавления товара в корзину по id.
    //Этот метод должен принимать UUID id и ничего не возвращать. Внутри метода вам нужно обратиться к StorageService и проверить, есть ли переданный в аргументах id в списке продуктов.
    //В теле метода вы обращаетесь к storage service, получаете Optional и, если он пустой (i̶s̶P̶r̶e̶s̶e̶n̶t̶ ̶=̶=̶ ̶f̶a̶l̶s̶e̶) (Использован Optional с orElseThrow для проверки и выброса исключения)
    //то вам нужно выбросить IllegalArgumentException().
    public void putProductIntoBasketById (UUID id) {
        storageService.getProductById(id).orElseThrow(() -> new IllegalArgumentException("no product found with id "+id));
        //Если же такой товар есть в StorageService, то достаточно добавить его в корзину, обратившись к ее компоненту.
        productBasket.addProduct(id);
    }

    //Метод отображения корзины пользователю.
    //Вам потребуется объект, представляющий корзину в виде JSON-объекта, чтобы показать его пользователю
    //Внутри метода getUserBasket вам нужно: обратиться к компоненту корзины ProductBasket, получить мапу товаров из корзины и преобразовать ее в UserBasket.
    //В этом вам снова поможет StreamAPI и StorageService.
    public UserBasket getUserBasket(){
        return new UserBasket(productBasket.getUnmodifableBasketMap()
                .entrySet()
                .stream()
                .map(uuidIntegerEntry -> new BasketItem(
                                storageService.getProductById(uuidIntegerEntry.getKey()).orElseThrow(() -> new IllegalArgumentException("no product found with id "+uuidIntegerEntry.getKey()))//Продукт
                                ,uuidIntegerEntry.getValue()))//Количество
                .toList());
    }
}
