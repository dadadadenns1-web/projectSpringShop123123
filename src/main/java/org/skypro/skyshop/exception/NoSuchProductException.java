package org.skypro.skyshop.exception;

//Добавьте свое исключение NoSuchProductException унаследованное от RuntimeException.
public class NoSuchProductException extends RuntimeException{
    public NoSuchProductException(){
        //super вызывается со значимым текстом (например, «Товар не найден»)
        super("Товар не найден");
    }
}
