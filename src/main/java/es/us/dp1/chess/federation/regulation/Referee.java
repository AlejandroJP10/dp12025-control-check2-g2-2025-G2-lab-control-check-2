package es.us.dp1.chess.federation.regulation;

import java.time.LocalDate;
import java.util.List;

import es.us.dp1.chess.federation.model.NamedEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Referee extends NamedEntity {

    @NotBlank
    @Size(min = 10, max = 10)
    String licenseNumber;

    @NotNull
    LocalDate certificationDate;
    
    @NotNull
    @ManyToOne(optional = false)
    Federation certifiedBy; 

    @ManyToMany
    List<ChessEvent> assignedTo; 

}
