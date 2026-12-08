package defi.ticketsupport.model;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@MappedSuperclass
@NoArgsConstructor
public class SuperModel {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
}
