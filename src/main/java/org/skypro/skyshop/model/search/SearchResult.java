package org.skypro.skyshop.model.search;

import java.util.UUID;

public class SearchResult {

    private final UUID id;
    private final String name;
    private final String contentType;

    private SearchResult(String name,String contentType,UUID id){
        this.name = name;
        this.contentType = contentType;
        this.id = id;
    }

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
