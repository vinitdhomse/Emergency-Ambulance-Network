package com.example.myapplication;

public class Ambulance {

    String name,number,address,dname,imageurl;

    public Ambulance() {
    }

    public Ambulance(String name, String number, String address, String dname, String imageurl) {
        this.name = name;
        this.number = number;
        this.address = address;
        this.dname = dname;
        this.imageurl = imageurl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public String getImageurl() {
        return imageurl;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }
}
