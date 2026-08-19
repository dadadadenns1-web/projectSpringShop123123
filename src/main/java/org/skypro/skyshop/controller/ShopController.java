package org.skypro.skyshop.controller;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.UUID;

@RestController
public class ShopController{
    private final StorageService storageService;
    private final SearchService searchService;
    private final BasketService basketService;

    public ShopController(StorageService storageService, SearchService searchService, BasketService basketService){
        this.storageService = storageService;
        this.searchService = searchService;
        this.basketService = basketService;
    }

    @GetMapping("/products")
    public Collection<Product> getAllProducts() {
        return storageService.getProductContainer().values();
    }
    @GetMapping("/articles")
    public Collection<Article> getAllArticles(){
        return storageService.getArticleContainer().values();
    }

    @GetMapping("/search")
    public Collection<SearchResult> getSearchResults(String pattern) {
        return searchService.search(pattern);
    }

    //В контроллер вам нужно добавить два метода.
    //Метод добавления продукта в корзину — @GetMapping(”/basket/{id}”)
    @GetMapping("/basket/{id}")
    public String addProduct(@PathVariable("id") UUID id){

        basketService.putProductIntoBasketById(id);//Если не добавится, то выбросится illegal argument exception
        //Этот метод должен возвращать строку вида “*Продукт успешно добавлен*”.
        return "*Продукт успешно добавлен*";
    }
    //Метод отображения корзины.
    //@GetMapping("/basket") public UserBasket getUserBasket()
    @GetMapping("/basket") public UserBasket getUserBasket(){
        return basketService.getUserBasket();
    }

}
