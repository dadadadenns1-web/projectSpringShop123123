package org.skypro.skyshop.errorHandler;

import com.fasterxml.jackson.annotation.JsonIgnore;

public final class ShopError {

    private final String code;
    private final String message;

    public ShopError(String code, String message) {
        this.code = code;
        this.message = message;
    }

    //Обработчик корректно возвращает ResponseEntity<ShopError> с установленным HTTP-кодом 404 и сообщением из исключения
    //Поэтому геттер на получение кода будет JsonIgnore
    @JsonIgnore
    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
