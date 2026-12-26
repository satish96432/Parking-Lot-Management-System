package repositories;
import enums.*; import exceptions.OperatorNotFoundException; import models.*; import java.util.Optional;
public class GateRepository { private final RepositorySupport<Gate> db=new RepositorySupport<>(Gate.class);
 public GateRepository(OperatorRepository operators)throws OperatorNotFoundException{if(db.count()==0){for(int i=1;i<=2;i++){Operator op=operators.getOperatorById((long)i).orElseThrow(OperatorNotFoundException::new);Gate g=new Gate();g.setGateType(i==1?GateType.ENTRY:GateType.EXIT);g.setGateStatus(GateStatus.OPEN);g.setGateOperator(op);saveGate(g);}}}
 public Gate saveGate(Gate x){return db.save(x);} public Optional<Gate> getGateById(Long id){return db.find(id);}
}
