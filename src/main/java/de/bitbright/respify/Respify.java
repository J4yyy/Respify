package de.bitbright.respify;

import org.springframework.core.annotation.Order;

public class Respify {
    @Order(1)
    private String timestamp;
    @Order(2)
    private String message;
    @Order(3)
    private Object data;

    public Respify(String message, String timestamp, Object data) {
        this.message = message;
        this.timestamp = timestamp;
        this.data = data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public Object getData() {
        return this.data;
    }
}