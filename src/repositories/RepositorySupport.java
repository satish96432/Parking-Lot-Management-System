package repositories;
import models.BaseModel;
import org.hibernate.Session;
import java.util.Optional;
public class RepositorySupport<T extends BaseModel> {
 private final Class<T> type;
 public RepositorySupport(Class<T> type){this.type=type;}
 public T save(T entity){return HibernateUtil.inTransaction(s->{T managed;if(entity.getId()==0){s.persist(entity);managed=entity;}else{managed=s.merge(entity);}s.flush();return managed;});}
 public Optional<T> find(Long id){return HibernateUtil.inTransaction(s->Optional.ofNullable(s.get(type,id)));}
 public long count(){return HibernateUtil.inTransaction(s->s.createQuery("select count(x) from "+type.getSimpleName()+" x",Long.class).getSingleResult());}
}
