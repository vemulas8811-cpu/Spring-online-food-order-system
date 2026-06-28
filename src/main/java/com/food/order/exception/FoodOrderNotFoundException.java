package com.food.order.exception;

public class FoodOrderNotFoundException extends RuntimeException{
    public FoodOrderNotFoundException(String message){
        super(message);
    }

}