package com.bsit.codegeneration.record;

import java.util.List;

public record Account(List<Transaction> transactions) {

    public static class Builder {

        private List<Transaction> transactions;

        public Builder transactions(List<Transaction> transactions) {
            this.transactions = transactions;
            return this;
        }

        public Account build() {
            return new Account(transactions);
        }
    }
}
