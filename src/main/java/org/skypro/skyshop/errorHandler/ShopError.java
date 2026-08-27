package org.skypro.skyshop.errorHandler;

import com.fasterxml.jackson.annotation.JsonIgnore;

public final class ShopError {
    //Ошибку, которая говорит о том что товар не найден, мы будем возвращать пользователю в виде JSON.
    // Для этого нам понадобится отдельный класс, который можно назвать ShopError. Он будет немодифицируемым и иметь два строковых поля:
    //code: код ошибки в виде строки.
    private final String code;
    //message: сообщение об ошибке.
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
