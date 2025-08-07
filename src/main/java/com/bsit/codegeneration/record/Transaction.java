package com.bsit.codegeneration.record;

import java.util.List;

public record Transaction(Account account) {

    public static class Builder {

        private Account account;

        public Builder account(Account account) {
            this.account = account;
            return this;
        }

        public Transaction build() {
            return new Transaction(account);
        }
    }
}
