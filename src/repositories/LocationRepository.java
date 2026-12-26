package repositories;
import models.Location; import java.util.Optional;
public class LocationRepository { private final RepositorySupport<Location> db=new RepositorySupport<>(Location.class);
 public LocationRepository(){if(db.count()==0){saveLocation(new Location());saveLocation(new Location());saveLocation(new Location());}}
 public Location saveLocation(Location x){return db.save(x);} public Optional<Location> getLocationById(Long id){return db.find(id);}
}
