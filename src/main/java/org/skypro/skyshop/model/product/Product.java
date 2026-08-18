//Классы товаров Product - в пакет model.product
package org.skypro.skyshop.model.product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

import java.util.Objects;

public abstract class Product implements Searchable {

    //Завести private final - поле с типом UUID, которое называется id.
    private final UUID id;
    private final String name;

    //Сами поля id нужно принимать в конструкторе,
    //модифицируя его и добавив поле id в список параметров конструктора.
    //В̶ ̶с̶л̶у̶ч̶а̶е̶ ̶с̶ ̶P̶r̶o̶d̶u̶c̶t̶ ̶д̶о̶б̶а̶в̶ь̶т̶е̶ ̶п̶о̶л̶е̶ ̶i̶d̶ ̶в̶ ̶к̶о̶н̶с̶т̶р̶у̶к̶т̶о̶р̶ы̶ ̶в̶с̶е̶х̶ ̶к̶л̶а̶с̶с̶о̶в̶-̶п̶о̶т̶о̶м̶к̶о̶в̶,̶ ̶т̶а̶к̶ ̶к̶а̶к̶ ̶к̶о̶н̶с̶т̶р̶у̶к̶т̶о̶р̶ы̶ ̶н̶е̶ ̶н̶а̶с̶л̶е̶д̶у̶ю̶т̶с̶я̶.̶
    //конструкторы в классах потомках наследуют от super(параметры)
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

    //добавьте аннотацию @JsonIgnore над методами геттерами getSearchTerm и getContentType в классах Product и Article соответственно.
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

    //Добавить геттер для этого поля. После добавления геттера эти классы начнут реализовывать интерфейс Searchable.
    @Override
    public UUID getId() {
        return id;
    }

}
