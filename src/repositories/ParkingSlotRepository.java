package repositories;
import enums.*;import exceptions.ParkingFloorNotFoundException;import models.*;import java.util.*;
public class ParkingSlotRepository {private final RepositorySupport<ParkingSlot> db=new RepositorySupport<>(ParkingSlot.class);
 public void populateDummyParkingSlots(ParkingFloorRepository floors)throws ParkingFloorNotFoundException{ParkingFloor f=floors.getParkingFloorsById(1L).orElseThrow(ParkingFloorNotFoundException::new);if(db.count()==0){saveParkingSlot(makeSlot("PQR",List.of(VehicleType.BIKE),f));saveParkingSlot(makeSlot("LKJ",List.of(VehicleType.CAR,VehicleType.BIKE),f));saveParkingSlot(makeSlot("CXF",List.of(VehicleType.BUS,VehicleType.TRUCK),f));}}
 public ParkingSlot makeSlot(String n,List<VehicleType> types,ParkingFloor f){ParkingSlot s=new ParkingSlot();s.setSlotNumber(n);s.setAllowedVehicleTypes(types);s.setParkingSlotStatus(ParkingSlotStatus.UNOCCUPIED);s.setParkingFloor(f);return s;}
 public ParkingSlot saveParkingSlot(ParkingSlot x){return db.save(x);}
}
