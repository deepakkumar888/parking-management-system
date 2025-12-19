package com.parking.model;
public class ParkingSlot {
    private int slot; private boolean occ;
    public ParkingSlot(int s){slot=s;}
    public boolean isOccupied(){return occ;}
    public void park(){occ=true;}
    public void free(){occ=false;}
    public int getSlotNumber(){return slot;}
}