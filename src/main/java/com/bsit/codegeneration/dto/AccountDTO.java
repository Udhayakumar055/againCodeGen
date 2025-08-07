package com.bsit.codegeneration.dto;

import java.util.List;

public class AccountDTO {

    private String ID;

    private String authorities;

    private Long balance;

    private String password;

    private String username;

    private String accountHolderName;

    private List<TransactionDTO> transactionList;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getAuthorities() {
        return authorities;
    }

    public void setAuthorities(String authorities) {
        this.authorities = authorities;
    }

    public Long getBalance() {
        return balance;
    }

    public void setBalance(Long balance) {
        this.balance = balance;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public List<TransactionDTO> getTransactionList() {
        return transactionList;
    }

    public void setTransactionList(List<TransactionDTO> transactionList) {
        this.transactionList = transactionList;
    }

    public static class Builder {

        private AccountDTO instance = new AccountDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder authorities(String authorities) {
            instance.setAuthorities(authorities);
            return this;
        }

        public Builder balance(Long balance) {
            instance.setBalance(balance);
            return this;
        }

        public Builder password(String password) {
            instance.setPassword(password);
            return this;
        }

        public Builder username(String username) {
            instance.setUsername(username);
            return this;
        }

        public Builder accountHolderName(String accountHolderName) {
            instance.setAccountHolderName(accountHolderName);
            return this;
        }

        public Builder transactionList(List<TransactionDTO> transactionList) {
            instance.setTransactionList(transactionList);
            return this;
        }

        public AccountDTO build() {
            return instance;
        }
    }
}
