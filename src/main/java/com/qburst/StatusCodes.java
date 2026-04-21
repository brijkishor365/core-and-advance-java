package com.qburst;

public enum StatusCodes {
    SUCCESS(100),FAILED(500),PENDING(200);

    private int code;

    StatusCodes(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
