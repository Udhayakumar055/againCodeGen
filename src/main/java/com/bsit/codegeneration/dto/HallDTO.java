package com.bsit.codegeneration.dto;

public class HallDTO {

    private String ID;

    private String address;

    private String capacity;

    private String city;

    private String contactNo;

    private String hallid;

    private String hallName;

    private String hallcost;

    private String hallservice;

    private String image;

    private String hallname;

    private String cost;

    private String service;

    private String contactno;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getHallid() {
        return hallid;
    }

    public void setHallid(String hallid) {
        this.hallid = hallid;
    }

    public String getHallName() {
        return hallName;
    }

    public void setHallName(String hallName) {
        this.hallName = hallName;
    }

    public String getHallcost() {
        return hallcost;
    }

    public void setHallcost(String hallcost) {
        this.hallcost = hallcost;
    }

    public String getHallservice() {
        return hallservice;
    }

    public void setHallservice(String hallservice) {
        this.hallservice = hallservice;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getHallname() {
        return hallname;
    }

    public void setHallname(String hallname) {
        this.hallname = hallname;
    }

    public String getCost() {
        return cost;
    }

    public void setCost(String cost) {
        this.cost = cost;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getContactno() {
        return contactno;
    }

    public void setContactno(String contactno) {
        this.contactno = contactno;
    }

    public static class Builder {

        private HallDTO instance = new HallDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder address(String address) {
            instance.setAddress(address);
            return this;
        }

        public Builder capacity(String capacity) {
            instance.setCapacity(capacity);
            return this;
        }

        public Builder city(String city) {
            instance.setCity(city);
            return this;
        }

        public Builder contactNo(String contactNo) {
            instance.setContactNo(contactNo);
            return this;
        }

        public Builder hallid(String hallid) {
            instance.setHallid(hallid);
            return this;
        }

        public Builder hallName(String hallName) {
            instance.setHallName(hallName);
            return this;
        }

        public Builder hallcost(String hallcost) {
            instance.setHallcost(hallcost);
            return this;
        }

        public Builder hallservice(String hallservice) {
            instance.setHallservice(hallservice);
            return this;
        }

        public Builder image(String image) {
            instance.setImage(image);
            return this;
        }

        public Builder hallname(String hallname) {
            instance.setHallname(hallname);
            return this;
        }

        public Builder cost(String cost) {
            instance.setCost(cost);
            return this;
        }

        public Builder service(String service) {
            instance.setService(service);
            return this;
        }

        public Builder contactno(String contactno) {
            instance.setContactno(contactno);
            return this;
        }

        public HallDTO build() {
            return instance;
        }
    }
}
