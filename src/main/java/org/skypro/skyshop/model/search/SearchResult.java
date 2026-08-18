//Не забудьте поместить класс в нужный пакет?
package org.skypro.skyshop.model.search;

import java.util.UUID;

//Создайте новый класс SearchResult, который будет моделью результата поиска.
public class SearchResult {
    //Класс должен быть неизменяемым (immutalbe). Это значит, что все поля должны иметь модификатор final и задаваться в конструкторе.
    private final UUID id;
    private final String name;
    private final String contentType;

    //Добавьте в него строковые поля id, name и contentType
    private SearchResult(String name,String contentType,UUID id){
        this.name = name;
        this.contentType = contentType;
        this.id = id;
    }
    //Для простоты создания SearchResult из интерфейса Searchable напишите публичный статический метод fromSearchable внутри класса SearchResult.
    //статический фабричный метод
    public static SearchResult fromSearchable(Searchable searchable){
        return new SearchResult(searchable.getName(),searchable.getContentType(),searchable.getId());
    }

    //геттеры чтобы видел результат поиска
    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }

    public String getContentType() {
        return contentType;
    }
}
