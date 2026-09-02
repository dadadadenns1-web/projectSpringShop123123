package org.skypro.skyshop.errorHandler;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ShopControllerAdvice {

    @ExceptionHandler(NoSuchProductException.class)
    public ResponseEntity<ShopError> handleNoSuchProductException(NoSuchProductException e){
        //Обработчик должен возвращать ResponseEntity<ShopError> с HTTP кодом 404.
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ShopError("1235",e.getMessage()));
    }

}
