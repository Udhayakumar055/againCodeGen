package com.bsit.codegeneration.record;

import java.util.List;

public record Payment() {

    public static class Builder {

        public Payment build() {
            return new Payment();
        }
    }
}
