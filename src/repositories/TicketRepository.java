package repositories;
import models.Ticket;
public class TicketRepository {private final RepositorySupport<Ticket> db=new RepositorySupport<>(Ticket.class);public Ticket saveTicket(Ticket x){return db.save(x);}}
