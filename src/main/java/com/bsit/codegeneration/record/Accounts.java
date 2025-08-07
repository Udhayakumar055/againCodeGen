package com.bsit.codegeneration.record;

import java.util.List;

public record Accounts() {

    public static class Builder {

        public Accounts build() {
            return new Accounts();
        }
    }
}
