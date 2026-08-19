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

@Service
public class StorageService {

    private final Map<UUID, Product> productContainer;
    private final Map<UUID, Article> articleContainer;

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

    public StorageService(Collection<Product> productList,Collection<Article> articleList) {
        this.productContainer = productList.stream().collect(Collectors.toMap(Product::getId, product -> product));
        this.articleContainer = articleList.stream().collect(Collectors.toMap(Article::getId, article -> article));
    }

    public StorageService(){
        this(getTestProductList(), getTestArticleList());
    }


    public Map<UUID, Product> getProductContainer() {
        return productContainer;
    }
    public Map<UUID, Article> getArticleContainer() {
        return articleContainer;
    }

    // допишите метод в StorageService, который получает продукт по id и возвращает Optional<Product>.
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(this.getProductContainer().get(id));
    }


    public Collection<Searchable> getAllStorageSearchables(){
        return Stream.of(this.getProductContainer().values(),this.getArticleContainer().values()).flatMap(Collection::stream).map(x -> (Searchable)x).toList();
    }
}

