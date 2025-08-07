package com.bsit.codegeneration.record;

import java.util.List;

public record Employees() {

    public static class Builder {

        public Employees build() {
            return new Employees();
        }
    }
}
