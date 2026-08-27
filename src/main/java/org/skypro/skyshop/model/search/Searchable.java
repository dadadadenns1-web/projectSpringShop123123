package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {

    String getSearchTerm();

    String getContentType();

    String getName();

    default void printStringRepresentation() {
        System.out.println(getName() + " - " + getContentType());
    }

    UUID getId();
}
