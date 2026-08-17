// создайте класс контроллера ShopController в пакете controller
package org.skypro.skyshop.controller;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

//Чтобы контроллер корректно работал и возвращал JSON-ответы, обязательно пометьте его аннотацией @RestController.
// Без неё ваш контроллер не будет обрабатываться как REST, и браузер не получит нужные данные.
@RestController
public class ShopController{
    private final StorageService storageService;
    private final SearchService searchService;

    //Этот класс должен обращаться к сервису StorageService и получать продукты и статьи.
    public ShopController(StorageService storageService, SearchService searchService){
        this.storageService = storageService;
        this.searchService = searchService;
    }

    //Создадим два метода, которые должны возвращать соответственно все продукты или все статьи, доступные в StorageService.
    @GetMapping("/products")
    public Collection<Product> getAllProducts() {
        return storageService.getProductContainer().values();
    }
    @GetMapping("/articles")
    public Collection<Article> getAllArticles(){
        return storageService.getArticleContainer().values();
    }

    //Добавьте новый метод в контроллер. Это должен быть @GET-метод с путем /search.
    // Он должен принимать аргумент pattern, который будет той самой строкой поиска. Метод должен возвращать коллекцию объектов SearchResult.
    @GetMapping("/search")
    public Collection<SearchResult> getSearchResults(String pattern) {
        return searchService.search(pattern);
    }

}
