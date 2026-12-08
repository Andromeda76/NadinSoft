package defi.ticketsupport.repository;


import defi.ticketsupport.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TicketRepository extends JpaRepository<Ticket, Integer> {

}
