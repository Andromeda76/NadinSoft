package defi.ticketsupport.service.mapper;


import defi.ticketsupport.model.Ticket;
import org.mapstruct.*;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TicketMapper {


    Ticket pvmToEntity(TicketPVM ticketPVM);

    TicketPVM entityToPVM(Ticket ticket);

    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Ticket patchTicketFromDto(TicketPVM pvm, @MappingTarget Ticket target);

}
