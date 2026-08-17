//Интерфейс Searchable - для него нужно будет создавать пакет model.search
package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {

    String getSearchTerm();

    String getContent();

    String getName();

    default void printStringRepresentation() {
        System.out.println(getName() + " - " + getContent());
    }

    //В интерфейс Searchable добавьте метод getId(), который возвращает UUID(java.util.UUID)//.
    UUID getId();
}
