package com.example.myapplication;

public class Request {

    String name,number,des,address,dname;

    public Request() {
    }

    public Request(String name, String number, String des, String address, String dname) {
        this.name = name;
        this.number = number;
        this.des = des;
        this.address = address;
        this.dname = dname;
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

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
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
}
