package es.us.dp1.chess.federation.regulation;

import java.util.List;

/**
 * DTO con el formato JSON que devuelve GET /api/v1/federation/{idFederation}/records
 */
public record HistoricalRecordDTO(String federationData, List<EventRecordDTO> events) {

    public record EventRecordDTO(String eventName, List<String> participants) {
    }
}
