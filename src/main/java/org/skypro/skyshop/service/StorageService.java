//Создайте класс StorageService в пакете service
package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Добавьте над классом StorageService аннотацию @Service, чтобы Spring мог зарегистрировать его как управляемый объект и предоставлять этот класс другим классам
@Service
public class StorageService {

    //Этот класс должен содержать в себе две private final:
    //Map<UUID, Product> — хранилище продуктов,
    private final Map<UUID, Product> productContainer;
    //Map<UUID,Article> — хранилище статей.
    private final Map<UUID, Article> articleContainer;

    //В конструкторе сервиса заполните эти мапы тестовыми данными из метода main нашего предыдущего проекта
    //Для этого лучше всего сделать отдельный приватный метод и вызывать его в конструкторе
    //теперь нужно добавлять всем объектам идентификаторы. Это можно сделать с помощью метода UUID.randomUUID().
    private static List<Product> getTestProductList() {
        return List.of(new DiscountedProduct("Диван", 10000, 20,UUID.randomUUID()),
                new SimpleProduct("Кресло", 5000, UUID.randomUUID()),
                new DiscountedProduct("Стол", 8000, 50,UUID.randomUUID()),
                new FixPriceProduct("Табурет",UUID.randomUUID()),
                new SimpleProduct("Матрас", 15000, UUID.randomUUID()),
                new SimpleProduct("Подушка", 3000, UUID.randomUUID()),
                new SimpleProduct("Подушка", 3000, UUID.randomUUID()),
                new SimpleProduct("Авто", 500_000, UUID.randomUUID()),
                new SimpleProduct("Баян", 50_000, UUID.randomUUID()));
    }
    private static List<Article> getTestArticleList() {
        return List.of(new Article("Твердотельный накопитель", "Твердотельный накопитель (англ. solid-state drive, SSD)" +
                        " — компьютерное энергонезависимое не механическое запоминающее устройство на основе микросхем памяти," +
                        " альтернатива жёстким дискам (HDD). Наиболее распространённый вид твердотельных накопителей использует" +
                        " для хранения данных флеш-память типа NAND, однако существуют варианты, в которых накопитель создаётся" +
                        " на базе DRAM-памяти, снабжённой дополнительным источником питания — аккумулятором[1]. Помимо собственно" +
                        " микросхем памяти, подобный накопитель содержит управляющую микросхему — контроллер.",UUID.randomUUID()),
                new Article("Телефон", "Телефо́н (от др.-греч. τῆλε «далеко» + φωνή «голос», «звук») — аппарат," +
                        " имеющий трубку и сигнальное устройство для вызова[1], предназначенный для передачи речи с" +
                        " помощью электрических сигналов. Термин «телефон» используется как для обозначения такого" +
                        " аппарата, так и в качестве названия вида электросвязи[2].",UUID.randomUUID()),
                new Article("Микрофон", "Микрофо́н (от греч. μικρός — маленький, φωνη — голос) — электроакустический прибор," +
                        " преобразующий звуковые колебания в электрический сигнал.",UUID.randomUUID()),
                new Article("Компьютерная клавиатура", "Компью́терная клавиату́ра — устройство ввода информации," +
                        " представляющее собой набор клавиш (кнопок), расположенных в определённом порядке. " +
                        "Может быть как отдельным устройством, подключаемым по интерфейсу USB или PS/2, так и встроенной" +
                        " (например, в ноутбук или терминал). Бывает совмещена в одно устройство с тачпадом," +
                        " тензометрическим джойстиком или трекболом.",UUID.randomUUID()),
                new Article("Мебель", "Ме́бель (фр. meuble, от лат. mobile — движимый, подвижный)" +
                        " — совокупность передвижных или встроенных изделий для обстановки жилых и" +
                        " общественных помещений и различных зон пребывания человека[1].",UUID.randomUUID()),
                new Article("Мебель", "Ме́бель (фр. meuble, от лат. mobile — движимый, подвижный)" +
                        " — совокупность передвижных или встроенных изделий для обстановки жилых и" +
                        " общественных помещений и различных зон пребывания человека[1].",UUID.randomUUID()));
    }

    //Данный Map нужно создавать в конструкторе класса StorageService
    public StorageService(Collection<Product> productList,Collection<Article> articleList) {
        this.productContainer = productList.stream().collect(Collectors.toMap(Product::getId, product -> product));
        this.articleContainer = articleList.stream().collect(Collectors.toMap(Article::getId, article -> article));
    }
    //тестовый конструктор
    public StorageService(){
        this(getTestProductList(), getTestArticleList());
    }

    //Напишите два метода:
    //возвращающий коллекцию всех продуктов.
    public Map<UUID, Product> getProductContainer() {
        return productContainer;
    }
    //возвращающий коллекцию всех статей,
    public Map<UUID, Article> getArticleContainer() {
        return articleContainer;
    }

    //Сделайте так, чтобы сервис хранения (StorageService) умел возвращать нам коллекцию объектов типа Searchable, по которой мы сможем искать в SearchService
    //возвращает коллекцию Searchable путем объединения всех статей и всех продуктов в одну коллекцию внутри метода.
    public Collection<Searchable> getAllStorageSearchables(){
        return Stream.of(getProductContainer().values(),getArticleContainer().values()).flatMap(Collection::stream).map(x -> (Searchable)x).toList();
    }
}

