package org.skypro.skyshop.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final StorageService storageService;

    public SearchService(StorageService storageService){
        this.storageService = storageService;
    }


    public Collection<SearchResult> search (String searchString){
        String lowerCaseSearchString = searchString.toLowerCase();
        return storageService.getAllStorageSearchables().stream()
                .filter(x -> x.getSearchTerm().toLowerCase().contains(lowerCaseSearchString))
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}
