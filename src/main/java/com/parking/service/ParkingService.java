package com.parking.service;
import com.parking.model.*;
import java.util.*;
public class ParkingService {
    List<ParkingSlot> slots=new ArrayList<>();
    Map<String,Ticket> map=new HashMap<>();
    public ParkingService(int c){for(int i=1;i<=c;i++)slots.add(new ParkingSlot(i));}
    public void parkVehicle(Vehicle v){
        for(ParkingSlot s:slots){
            if(!s.isOccupied()){
                s.park(); map.put(v.getVehicleNumber(),new Ticket(v.getVehicleNumber(),s.getSlotNumber()));
                System.out.println("Parked at "+s.getSlotNumber()); return;
            }
        } System.out.println("Full");
    }
    public void removeVehicle(String n){
        Ticket t=map.remove(n);
        if(t!=null){slots.get(t.getSlotNumber()-1).free(); System.out.println("Removed");}
        else System.out.println("Not found");
    }
}