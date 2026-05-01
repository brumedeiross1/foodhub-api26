package br.com.foodhub.foodhub_api.controller.handlers;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String msg) {
        super(msg);
    }
}