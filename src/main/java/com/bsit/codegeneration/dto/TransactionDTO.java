package com.bsit.codegeneration.dto;

public class TransactionDTO {

    private AccountDTO account;

    private String ID;

    private Long amount;

    private String timestamp;

    private String type;

    public AccountDTO getAccount() {
        return account;
    }

    public void setAccount(AccountDTO account) {
        this.account = account;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public static class Builder {

        private TransactionDTO instance = new TransactionDTO();;

        public Builder account(AccountDTO account) {
            instance.setAccount(account);
            return this;
        }

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder amount(Long amount) {
            instance.setAmount(amount);
            return this;
        }

        public Builder timestamp(String timestamp) {
            instance.setTimestamp(timestamp);
            return this;
        }

        public Builder type(String type) {
            instance.setType(type);
            return this;
        }

        public TransactionDTO build() {
            return instance;
        }
    }
}
