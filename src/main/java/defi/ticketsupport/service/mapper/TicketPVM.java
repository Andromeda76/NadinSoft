package defi.ticketsupport.service.mapper;


import com.fasterxml.jackson.annotation.JsonProperty;
import defi.ticketsupport.model.enumeration.TicketPriority;
import defi.ticketsupport.model.enumeration.TicketStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class TicketPVM {

    private Integer id;
    private String resolutionNotes;

    @NotNull
    @NotBlank(message = "Title must not be blank")
    private String subject;

    @NotNull
    @NotBlank(message = "Title must not be blank")
    private String description;

    @NotNull
    private TicketPriority ticketPriority;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime updatedAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime resolvedAt;

//    Role needed
//    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private TicketStatus ticketStatus;

}
