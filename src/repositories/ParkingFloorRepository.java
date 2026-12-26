package repositories;
import enums.ParkingFloorStatus; import exceptions.ParkingFloorNotFoundException; import models.*; import java.util.Optional; import java.util.List; import enums.*;
public class ParkingFloorRepository {private final RepositorySupport<ParkingFloor> db=new RepositorySupport<>(ParkingFloor.class);
 public void populateDummyParkingFloors()throws ParkingFloorNotFoundException{if(db.count()>0)return;ParkingFloor f=new ParkingFloor();f.setFloorNumber("XYZ");f.setParkingFloorStatus(ParkingFloorStatus.OPEN);saveParkingFloor(f);ParkingSlotRepository slots=new ParkingSlotRepository();slots.populateDummyParkingSlots(this);}
 public ParkingFloor saveParkingFloor(ParkingFloor x){return db.save(x);} public Optional<ParkingFloor> getParkingFloorsById(Long id){return db.find(id);}
}
