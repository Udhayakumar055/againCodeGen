package com.bsit.codegeneration.record;

import java.util.List;

public record Booking() {

    public static class Builder {

        public Booking build() {
            return new Booking();
        }
    }
}
