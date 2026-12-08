package defi.ticketsupport.controller;


import defi.ticketsupport.service.TicketService;
import defi.ticketsupport.service.mapper.TicketPVM;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/ticket")
public class TicketAPI {

    private final TicketService ticketService;


    @PostMapping("/save")
    public TicketPVM save(@Valid @RequestBody TicketPVM ticketPVM) {
        return ticketService.save(ticketPVM);
    }

    @PutMapping("/update")
    public TicketPVM update(@RequestBody TicketPVM ticketPVM) {
        return ticketService.update(ticketPVM);
    }

    @GetMapping("/{id}")
    public TicketPVM get(@PathVariable("id") Integer id) {
        return ticketService.findById(id);
    }

    @GetMapping("/findAll")
    public List<TicketPVM> findAll() {
        return ticketService.findAll();
    }

}
