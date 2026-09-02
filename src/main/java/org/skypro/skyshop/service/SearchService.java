package org.skypro.skyshop.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }


    public Collection<SearchResult> search(String searchString) {
        String lowerCaseSearchString = searchString.toLowerCase();
        Collection<Searchable> allStorageSearchables = storageService.getAllStorageSearchables();
        if (allStorageSearchables.isEmpty() || searchString.isBlank()) {
            //пустой список, если пуст
            return new ArrayList<SearchResult>();
        } else {
            return allStorageSearchables.stream()
                    .filter(x -> x.getSearchTerm().toLowerCase().contains(lowerCaseSearchString))
                    .map(SearchResult::fromSearchable)
                    .collect(Collectors.toList());
        }
    }
}
