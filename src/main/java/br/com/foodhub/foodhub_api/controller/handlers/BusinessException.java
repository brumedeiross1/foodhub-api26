package br.com.foodhub.foodhub_api.controller.handlers;

public class BusinessException extends RuntimeException {
    public BusinessException(String msg) {
        super(msg);
    }
}