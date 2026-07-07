package com.example.database.exception;

public class databaseNotFound  extends RuntimeException{
    public databaseNotFound(String text){
        super(text);
    }

}
