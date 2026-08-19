package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public final class Article implements Searchable {

    private final UUID id;
    private final String title;
    private final String text;

    public Article(String title, String text, UUID id) {
        if (title == null || text == null) {
            throw new IllegalArgumentException("Заголовок или текст не может быть null");
        }
        if (title.isBlank() || text.isBlank()) {
            throw new IllegalArgumentException("Заголовок или текст не может быть пустым или состоять из пробелов");
        }
        this.title = title;
        this.text = text;
        this.id = id;
    }

    @Override
    public String getName() {
        return title;
    }

    @Override
    public String toString() {
        return title + "\n" + text;
    }

    @Override @JsonIgnore
    public String getSearchTerm() {
        return toString();
    }

    @Override @JsonIgnore
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Article)) {
            return false;
        }
        return Objects.equals(getName().toLowerCase(), ((Article) obj).getName().toLowerCase());//через Objects.equals(name1, name2)
    }

    @Override
    public int hashCode() {
        return getName().toLowerCase().hashCode();
    }

    @Override
    public UUID getId() {
        return id;
    }
}
