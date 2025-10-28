package de.bitbright.respify;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.text.SimpleDateFormat;
import java.util.Date;

public class RespifyBuilder {
    private HttpStatus status;
    private String message;
    private String timestamp;
    private Object data;

    public RespifyBuilder ok() {
        this.status = HttpStatus.OK;
        return this;
    }

    public RespifyBuilder created() {
        this.status = HttpStatus.CREATED;
        return this;
    }

    public RespifyBuilder badRequest() {
        this.status = HttpStatus.BAD_REQUEST;
        return this;
    }

    public RespifyBuilder internalError() {
        this.status = HttpStatus.INTERNAL_SERVER_ERROR;
        return this;
    }

    public RespifyBuilder status(HttpStatus status) {
        this.status = status;
        return this;
    }

    public RespifyBuilder message(String message) {
        this.message = message;
        return this;
    }

    public RespifyBuilder timestamp(TimeStampFormat format) {
        Date now = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat(format.format + " - HH:mm:ss");
        this.timestamp = sdf.format(now);
        return this;
    }

    public RespifyBuilder data(Object data) {
        this.data = data;
        return this;
    }

    public ResponseEntity<Respify> build() {
        if(this.timestamp == null || this.timestamp.isEmpty()) {
            Date now = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat(TimeStampFormat.DMY.format + " - HH:mm:ss");
            this.timestamp = sdf.format(now);
        }

        Respify res = new Respify(this.message, this.timestamp, this.data);

        return new ResponseEntity<>(res, this.status);
    }
}
