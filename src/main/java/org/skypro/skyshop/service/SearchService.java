//Добавьте сервис поиска SearchService в пакет service
package org.skypro.skyshop.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

//SearchService как @Service с помощью аннотации.
@Service
public class SearchService {
    //В сервисе поиска нам нужно добавить сервис хранения (StorageService) как зависимость нашего SearchService и заставить спринг принести нам этот класс через конструктор. Для этого:
    //добавьте его как private final поле и инициализируйте в конструкторе.
    private final StorageService storageService;

    public SearchService(StorageService storageService){
        this.storageService = storageService;
    }

    //Напишем новый метод search в классе SearchService
    //Он должен принимать строку для поиска и возвращать коллекцию объектов SearchResult
    //Для написания метода воспользуйтесь Stream API. Сортировать результаты и дополнительно обрабатывать пока не надо.
    public Collection<SearchResult> search (String searchString){
        String lowerCaseSearchString = searchString.toLowerCase(); //преобразование в lowerCase вне потока, на случай если джава каждый раз приводит к lowerCase в потоке.
        return storageService.getAllStorageSearchables().stream().
                filter(x -> x.getSearchTerm().toLowerCase().contains(lowerCaseSearchString))//поиск на совпадении
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}
