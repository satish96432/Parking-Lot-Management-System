package repositories;
import models.Vehicle;import java.util.Optional;
public class VehicleRepository {private final RepositorySupport<Vehicle> db=new RepositorySupport<>(Vehicle.class);public Optional<Vehicle> getVehicleByNumber(String n){return HibernateUtil.inTransaction(s->s.createQuery("from Vehicle v where v.number=:n",Vehicle.class).setParameter("n",n).uniqueResultOptional());}public Vehicle saveVehicle(Vehicle x){return db.save(x);}}
