package es.us.dp1.chess.federation.regulation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.chess.federation.exceptions.ResourceNotFoundException;
import es.us.dp1.chess.federation.user.User;

@RestController
@RequestMapping("/api/v1/federation")
public class HistoricalRecordController {

    private final FederationService federationService;
    private final ChessEventService chessEventService;

    @Autowired
    public HistoricalRecordController(FederationService federationService, ChessEventService chessEventService) {
        this.federationService = federationService;
        this.chessEventService = chessEventService;
    }

    @GetMapping("/{idFederation}/records")
    public ResponseEntity<HistoricalRecordDTO> getHistoricalRecords(@PathVariable("idFederation") Integer idFederation) {
        // Solo ADMIN -> en otro caso 403
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"));
        if (!isAdmin)
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);

        // Federación inexistente -> 404
        Federation federation = federationService.getFederationById(idFederation)
                .orElseThrow(() -> new ResourceNotFoundException("Federation with id " + idFederation + " not found"));

        String federationData = federation.getName() + " - " + federation.getAcronym();

        List<HistoricalRecordDTO.EventRecordDTO> events = new ArrayList<>();
        for (ChessEvent event : chessEventService.getChessEventsByFederation(idFederation)) {
            List<User> users = chessEventService.getParticipantsByEventId(event.getId());
            List<String> participants = null;
            if (users != null && !users.isEmpty()) {
                participants = new ArrayList<>();
                for (User u : users) {
                    participants.add(u.getUsername());
                }
            }
            events.add(new HistoricalRecordDTO.EventRecordDTO(event.getName(), participants));
        }

        return new ResponseEntity<>(new HistoricalRecordDTO(federationData, events), HttpStatus.OK);
    }

}
