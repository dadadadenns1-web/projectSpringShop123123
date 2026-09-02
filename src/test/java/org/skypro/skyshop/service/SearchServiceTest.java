package org.skypro.skyshop.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

//Класс содержит 3 и более тестов обязательных сценариев, использованы @Mock для StorageService и @InjectMocks для SearchService. Используется аннотация ExtendWith
@ExtendWith(MockitoExtension.class)
// Тестирование сервиса поиска
public class SearchServiceTest {

    //Продумайте и разработайте несколько сценариев для проверки SearchService и StorageService в этом тесте. Используйте при тестировании моки.
    @Mock
    private StorageService storageServiceMock;

    @InjectMocks
    private SearchService searchService;

    private List<Searchable> getTestListOfSearchables(){
        return List.of(
                new SimpleProduct("TestProduct",2345,UUID.randomUUID())
                ,new SimpleProduct("ProductTwo",1234,UUID.randomUUID())
        );
    }

    //Поиск в случае отсутствия объектов в StorageService.
    @Test
    void searchReturnEmptyWhenStorageIsEmpty(){
        when(storageServiceMock.getAllStorageSearchables()).thenReturn(Collections.emptyList());//мок StorageService возвращает пустую коллекцию
        assertThat(searchService.search("123")).isEmpty();//используется assertThat(results).isEmpty()
    }

    //Поиск в случае, если объекты в StorageService есть, но нет подходящего.
    @Test
    void searchReturnEmptyWhenNoMatch(){
        when(storageServiceMock.getAllStorageSearchables()).thenReturn(getTestListOfSearchables());// возвращает коллекцию с тестовыми объектами
        assertThat(searchService.search(UUID.randomUUID().toString())).isEmpty();//используется assertThat(results).isEmpty() при несовпадающем pattern
    }

    @Test
    //Поиск, когда есть подходящий объект в StorageService.
    void searchFindExactMatchAndIgnoreCase(){
        when(storageServiceMock.getAllStorageSearchables()).thenReturn(getTestListOfSearchables());//мок возвращает объект с именем "TestProduct"

        Collection<SearchResult> searchList = searchService.search("Test");//поиск с pattern = "Test" возвращает список размером 1
        Assertions.assertEquals(1,searchList.size());
        Assertions.assertTrue(searchList.stream().allMatch(s -> s.getName().equals("TestProduct")));//Проверка, что объект тот который искали

        //Доп проверка на регистронезависимость
        searchList = searchService.search("test");
        Assertions.assertEquals(1,searchList.size());
        Assertions.assertTrue(searchList.stream().allMatch(s -> s.getName().equals("TestProduct")));
    }

    //Доп сценарий для теста
    @Test
    void searchReturnEmptyForBlankSearchString(){
        when(storageServiceMock.getAllStorageSearchables()).thenReturn(getTestListOfSearchables());

        Assertions.assertTrue(searchService.search("").isEmpty());
        Assertions.assertTrue(searchService.search(" ").isEmpty());
        Assertions.assertTrue(searchService.search("\n").isEmpty());
    }
}
