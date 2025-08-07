package com.bsit.codegeneration.dto;

public class BookingDTO {

    private String ID;

    private String cost;

    private String date;

    private String email;

    private String hallName;

    private String hid;

    private String name;

    private String payment;

    private String status;

    private String type;

    private String userID;

    private String hallname;

    private String userid;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getCost() {
        return cost;
    }

    public void setCost(String cost) {
        this.cost = cost;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHallName() {
        return hallName;
    }

    public void setHallName(String hallName) {
        this.hallName = hallName;
    }

    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment) {
        this.payment = payment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getHallname() {
        return hallname;
    }

    public void setHallname(String hallname) {
        this.hallname = hallname;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public static class Builder {

        private BookingDTO instance = new BookingDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder cost(String cost) {
            instance.setCost(cost);
            return this;
        }

        public Builder date(String date) {
            instance.setDate(date);
            return this;
        }

        public Builder email(String email) {
            instance.setEmail(email);
            return this;
        }

        public Builder hallName(String hallName) {
            instance.setHallName(hallName);
            return this;
        }

        public Builder hid(String hid) {
            instance.setHid(hid);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder payment(String payment) {
            instance.setPayment(payment);
            return this;
        }

        public Builder status(String status) {
            instance.setStatus(status);
            return this;
        }

        public Builder type(String type) {
            instance.setType(type);
            return this;
        }

        public Builder userID(String userID) {
            instance.setUserID(userID);
            return this;
        }

        public Builder hallname(String hallname) {
            instance.setHallname(hallname);
            return this;
        }

        public Builder userid(String userid) {
            instance.setUserid(userid);
            return this;
        }

        public BookingDTO build() {
            return instance;
        }
    }
}
