package com.bsit.codegeneration.record;

import java.util.List;

public record Employee() {

    public static class Builder {

        public Employee build() {
            return new Employee();
        }
    }
}
