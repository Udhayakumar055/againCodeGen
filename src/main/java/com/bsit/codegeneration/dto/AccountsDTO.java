package com.bsit.codegeneration.dto;

public class AccountsDTO {

    private String ID;

    private String accountHolderName;

    private String balance;

    private String user;

    private String host;

    private String currentConnections;

    private String totalConnections;

    private String maxSessionControlledMemory;

    private String maxSessionTotalMemory;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getCurrentConnections() {
        return currentConnections;
    }

    public void setCurrentConnections(String currentConnections) {
        this.currentConnections = currentConnections;
    }

    public String getTotalConnections() {
        return totalConnections;
    }

    public void setTotalConnections(String totalConnections) {
        this.totalConnections = totalConnections;
    }

    public String getMaxSessionControlledMemory() {
        return maxSessionControlledMemory;
    }

    public void setMaxSessionControlledMemory(String maxSessionControlledMemory) {
        this.maxSessionControlledMemory = maxSessionControlledMemory;
    }

    public String getMaxSessionTotalMemory() {
        return maxSessionTotalMemory;
    }

    public void setMaxSessionTotalMemory(String maxSessionTotalMemory) {
        this.maxSessionTotalMemory = maxSessionTotalMemory;
    }

    public static class Builder {

        private AccountsDTO instance = new AccountsDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder accountHolderName(String accountHolderName) {
            instance.setAccountHolderName(accountHolderName);
            return this;
        }

        public Builder balance(String balance) {
            instance.setBalance(balance);
            return this;
        }

        public Builder user(String user) {
            instance.setUser(user);
            return this;
        }

        public Builder host(String host) {
            instance.setHost(host);
            return this;
        }

        public Builder currentConnections(String currentConnections) {
            instance.setCurrentConnections(currentConnections);
            return this;
        }

        public Builder totalConnections(String totalConnections) {
            instance.setTotalConnections(totalConnections);
            return this;
        }

        public Builder maxSessionControlledMemory(String maxSessionControlledMemory) {
            instance.setMaxSessionControlledMemory(maxSessionControlledMemory);
            return this;
        }

        public Builder maxSessionTotalMemory(String maxSessionTotalMemory) {
            instance.setMaxSessionTotalMemory(maxSessionTotalMemory);
            return this;
        }

        public AccountsDTO build() {
            return instance;
        }
    }
}
