package com.cosmetics.inventarycosm_backend.common.exception;

public class StockInsuficienteException extends  RuntimeException{
    public  StockInsuficienteException(String msg){
        super(msg);
    }
}
