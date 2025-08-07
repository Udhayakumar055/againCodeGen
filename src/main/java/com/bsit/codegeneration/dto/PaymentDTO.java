package com.bsit.codegeneration.dto;

public class PaymentDTO {

    private String ID;

    private String cardNo;

    private String cost;

    private String cvv;

    private String email;

    private String expairyDate;

    private String userID;

    private String cardno;

    private String expairydate;

    private String userid;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getCost() {
        return cost;
    }

    public void setCost(String cost) {
        this.cost = cost;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getExpairyDate() {
        return expairyDate;
    }

    public void setExpairyDate(String expairyDate) {
        this.expairyDate = expairyDate;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getCardno() {
        return cardno;
    }

    public void setCardno(String cardno) {
        this.cardno = cardno;
    }

    public String getExpairydate() {
        return expairydate;
    }

    public void setExpairydate(String expairydate) {
        this.expairydate = expairydate;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public static class Builder {

        private PaymentDTO instance = new PaymentDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder cardNo(String cardNo) {
            instance.setCardNo(cardNo);
            return this;
        }

        public Builder cost(String cost) {
            instance.setCost(cost);
            return this;
        }

        public Builder cvv(String cvv) {
            instance.setCvv(cvv);
            return this;
        }

        public Builder email(String email) {
            instance.setEmail(email);
            return this;
        }

        public Builder expairyDate(String expairyDate) {
            instance.setExpairyDate(expairyDate);
            return this;
        }

        public Builder userID(String userID) {
            instance.setUserID(userID);
            return this;
        }

        public Builder cardno(String cardno) {
            instance.setCardno(cardno);
            return this;
        }

        public Builder expairydate(String expairydate) {
            instance.setExpairydate(expairydate);
            return this;
        }

        public Builder userid(String userid) {
            instance.setUserid(userid);
            return this;
        }

        public PaymentDTO build() {
            return instance;
        }
    }
}
