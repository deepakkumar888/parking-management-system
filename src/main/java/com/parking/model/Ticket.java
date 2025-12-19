package com.parking.model;
public class Ticket {
    private String v; private int s;
    public Ticket(String v,int s){this.v=v;this.s=s;}
    public int getSlotNumber(){return s;}
}