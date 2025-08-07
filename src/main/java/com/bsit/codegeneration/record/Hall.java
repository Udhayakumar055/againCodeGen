package com.bsit.codegeneration.record;

import java.util.List;

public record Hall() {

    public static class Builder {

        public Hall build() {
            return new Hall();
        }
    }
}
