package org.skypro.skyshop.model.product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

import java.util.Objects;

public abstract class Product implements Searchable {

    private final UUID id;
    private final String name;

    public Product(String name, UUID id) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустой строкой или null");//выброшено IllegalArgumentException
        }
        this.name = name;
        this.id = id;
    }

    public final String getName() {
        return name;
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();

    @Override @JsonIgnore
    public final String getSearchTerm() {
        return name;
    }

    @Override @JsonIgnore
    public final String getContentType() {
        return "PRODUCT";
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Product)) {
            return false;
        }
        return Objects.equals(getName().toLowerCase(), ((Product) obj).getName().toLowerCase());//через Objects.equals(name1, name2)
    }

    @Override
    public final int hashCode() {
        return getName().toLowerCase().hashCode();
    }

    @Override
    public UUID getId() {
        return id;
    }

}
