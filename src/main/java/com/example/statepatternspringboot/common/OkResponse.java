package com.example.statepatternspringboot.common;

public record OkResponse(int ok) {
    public static OkResponse DEFAULT_RESPONSE = new OkResponse(1);
}
