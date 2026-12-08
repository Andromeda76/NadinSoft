package defi.ticketsupport.service;


import defi.ticketsupport.model.Ticket;
import defi.ticketsupport.model.enumeration.TicketStatus;
import defi.ticketsupport.repository.TicketRepository;
import defi.ticketsupport.service.mapper.TicketMapper;
import defi.ticketsupport.service.mapper.TicketPVM;
import defi.ticketsupport.setting.custom_annotation.LogExecutionTime;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class TicketService {

    private final TicketMapper ticketMapper;
    private final TicketRepository ticketRepository;

    @LogExecutionTime
    public TicketPVM save(TicketPVM ticketPVM){
        ticketPVM.setTicketStatus(TicketStatus.OPEN);
        return ticketMapper.entityToPVM(
                ticketRepository.save(
                        ticketMapper.pvmToEntity(ticketPVM)));
    }


    @Transactional
    @LogExecutionTime
    public TicketPVM update(TicketPVM ticketPVM){
        Ticket ticket = checkTicketValues(ticketPVM);
       return ticketMapper.entityToPVM(ticketRepository.save(ticket));
    }


    @LogExecutionTime
    public List<TicketPVM> findAll() {
        List<Ticket> tickets = ticketRepository.findAll();
        return tickets.stream()
                .map(ticketMapper::entityToPVM)
                .collect(Collectors.toList());
    }


    @LogExecutionTime
    public TicketPVM findById(Integer id) {
        return ticketMapper.entityToPVM(ticketRepository
                .findById(id)
                .orElseThrow(
                        ()->new EntityNotFoundException("Ticket not found"))
        );
    }


    private Ticket checkTicketValues(TicketPVM ticketPVM){
        TicketPVM currenTicket = findById(ticketPVM.getId());
        statusHandler(ticketPVM, currenTicket.getTicketStatus().getId());
        return ticketMapper.patchTicketFromDto(ticketPVM, ticketMapper.pvmToEntity(currenTicket));
    }


    private void statusHandler(TicketPVM ticketPVM, int currentStatus){
        if (ticketPVM.getTicketStatus() != null){
            int newStatus = ticketPVM.getTicketStatus().getId();
            if (newStatus < currentStatus){
                throw new RuntimeException("Status can not back to previous stage");
            }
        }
    }


}




























