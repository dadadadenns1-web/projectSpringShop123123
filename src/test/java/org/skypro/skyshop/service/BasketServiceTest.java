package org.skypro.skyshop.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTest {

    @Mock
    ProductBasket productBasket;
    @Mock
    StorageService storageService;
    @InjectMocks
    BasketService basketService;

    private List<Product> getListOfTestProducts(){
        return List.of(
                new SimpleProduct("TestProductOne",100,UUID.randomUUID())
                ,new DiscountedProduct("TestProductTwo",500,40,UUID.randomUUID())
                ,new FixPriceProduct("TestProductThree",UUID.randomUUID())
                ,new SimpleProduct("TestProductFour",500,UUID.randomUUID())
        );
    }

    private Optional<Product> getOptionalTestProduct(){
        return Optional.of(getListOfTestProducts().get(0));
    }

    //Добавление несуществующего товара в корзину приводит к выбросу исключения.
    @Test
    void addingANonExistingProduct(){
        UUID testId = UUID.randomUUID();
        //В тесте с добавлением в корзину несуществующего товара StorageService возвращает Optional.empty()
        when(storageService.getProductById(testId)).thenReturn(Optional.empty());
        //используется assertThrows(I̶l̶l̶e̶g̶a̶l̶A̶r̶g̶u̶m̶e̶n̶t̶E̶x̶c̶e̶p̶t̶i̶o̶n̶.̶c̶l̶a̶s̶s̶, () -> basketService.addProduct(invalidId))
        //был создан класс NoSuchProductException.class
        Assertions.assertThrows(NoSuchProductException.class, () -> basketService.putProductIntoBasketById(testId));
    }

    //Добавление существующего товара вызывает метод addProduct у мока ProductBasket.
    @Test
    void addingExistingProduct(){
        UUID testId = UUID.randomUUID();
        //В тесте с добавлением в корзину существующего товара StorageService возвращает Optional.of(product)
        when(storageService.getProductById(testId)).thenReturn(getOptionalTestProduct());//Возвращает тестовый продукт, при testId
        basketService.putProductIntoBasketById(testId);//Использование метода
        //используется verify(productBasket, times(1)).addProduct(validId)
        verify(productBasket,times(1)).addProduct(testId);//Проверка, что метод был вызван
    }

    //Метод getUserBasket возвращает пустую корзину, если ProductBasket пуст.
    @Test
    void checkingEmptyBasket(){
        //В тесте с получением корзины мок ProductBasket возвращает пустую мапу
        when(productBasket.getUnmodifableBasketMap()).thenReturn(Collections.unmodifiableMap(new HashMap<>()));
        //присутствуют проверки assertThat(userBasket.getItems()).isEmpty()
        assertThat(basketService.getUserBasket().getBasketItems()).isEmpty();
        //и assertThat(userBasket.getTotal()).isZero()
        assertThat(basketService.getUserBasket().getTotalCost()).isZero();
    }

    //Метод getUserBasket возвращает подходящую корзину, если в ProductBasket есть товары.
    @Test
    void checkingNonEmptyBasket(){
        HashMap<UUID, Integer> testProductBasket = new HashMap<>(); //Карта, которую будет выдавать мок product basket
        int total = 0;//Цена всего для теста
        int differentProductCounter = 0;//Количество разных продуктов для теста
        for(Product product:getListOfTestProducts()){
            // мок StorageService возвращает продукт с ценой
            when(storageService.getProductById(product.getId())).thenReturn(Optional.of(product));
            differentProductCounter++;
            //заполнение карты
            for (int i = 0; i < differentProductCounter; i++) {//Каждый новый продукт будет по количеству на 1 больше. Первый продукт всего 1, второй по два, третий по три...
                testProductBasket.compute(product.getId(), (k,v)-> (v == null)? 1:++v);
                total += product.getPrice();
            }
        }
        //В тесте с получением корзины мок ProductBasket возвращает мапу id → количество
        when(productBasket.getUnmodifableBasketMap()).thenReturn(Collections.unmodifiableMap(testProductBasket));
        //выполнена проверка размера списка и total = цена × количество
        assertThat(basketService.getUserBasket().getBasketItems().size()).isEqualTo(differentProductCounter);//Сколько разных товаров должно быть
        assertThat(basketService.getUserBasket().getTotalCost()).isEqualTo(total);

    }
}
