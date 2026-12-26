package repositories;
import exceptions.LocationNotFoundException; import models.*; import java.util.Optional;
public class OperatorRepository { private final RepositorySupport<Operator> db=new RepositorySupport<>(Operator.class); private final LocationRepository locations;
 public OperatorRepository(LocationRepository r)throws LocationNotFoundException{locations=r;if(db.count()==0)populate();}
 private void populate()throws LocationNotFoundException{for(int i=1;i<=2;i++){Location l=locations.getLocationById((long)i).orElseThrow(LocationNotFoundException::new);Operator o=new Operator();o.setName(i==1?"John":"Tom");o.setEmpId(i);o.setAddress(l);saveOperator(o);}}
 public Operator saveOperator(Operator x){return db.save(x);} public Optional<Operator> getOperatorById(Long id){return db.find(id);}
}
