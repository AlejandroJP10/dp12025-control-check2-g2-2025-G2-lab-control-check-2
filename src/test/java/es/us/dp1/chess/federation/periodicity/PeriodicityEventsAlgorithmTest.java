package es.us.dp1.chess.federation.periodicity;

import java.time.LocalDate;

import es.us.dp1.chess.federation.regulation.ChessEvent;
import es.us.dp1.chess.federation.regulation.EventCategory;
import es.us.dp1.chess.federation.regulation.Federation;
import es.us.dp1.chess.federation.regulation.InvalidPeriodicityForANewChessEvent;
import es.us.dp1.chess.federation.regulation.periodicity.PeriodicityEventsAlgorithm;
import es.us.dp1.chess.federation.regulation.periodicity.ValidAlgorithm;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PeriodicityEventsAlgorithmTest {

    // This is your SUT. You MUST NOT modify this line.
    PeriodicityEventsAlgorithm algorithm = new ValidAlgorithm();

    // Please specify as many tests as you need

    // Misma federación y categoría, diferencia (10 días) menor que el mínimo (30) -> excepción
    @Test
    public void sameFederationAndCategoryWithFewerDaysThrowsException() {
        ChessEvent previous = createEvent(LocalDate.of(2025, 1, 1), EventCategory.WORLD, 1);
        ChessEvent newEvent = createEvent(LocalDate.of(2025, 1, 11), EventCategory.WORLD, 1);

        Assertions.assertThrows(InvalidPeriodicityForANewChessEvent.class,
                () -> algorithm.validatePeriodicityEvents(newEvent, previous, 30));
    }

    // Misma federación y categoría, diferencia (30 días) igual al mínimo (30) -> excepción
    @Test
    public void sameFederationAndCategoryWithExactlyMinDaysThrowsException() {
        ChessEvent previous = createEvent(LocalDate.of(2025, 1, 1), EventCategory.WORLD, 1);
        ChessEvent newEvent = createEvent(LocalDate.of(2025, 1, 31), EventCategory.WORLD, 1);

        Assertions.assertThrows(InvalidPeriodicityForANewChessEvent.class,
                () -> algorithm.validatePeriodicityEvents(newEvent, previous, 30));
    }

    // Misma federación y categoría, diferencia (31 días) mayor que el mínimo (30) -> sin excepción
    @Test
    public void sameFederationAndCategoryWithMoreThanMinDaysDoesNotThrow() {
        ChessEvent previous = createEvent(LocalDate.of(2025, 1, 1), EventCategory.WORLD, 1);
        ChessEvent newEvent = createEvent(LocalDate.of(2025, 2, 1), EventCategory.WORLD, 1);

        Assertions.assertDoesNotThrow(() -> algorithm.validatePeriodicityEvents(newEvent, previous, 30));
    }

    // Distinta federación (misma categoría y pocos días) -> sin excepción
    @Test
    public void differentFederationsDoNotThrow() {
        ChessEvent previous = createEvent(LocalDate.of(2025, 1, 1), EventCategory.WORLD, 1);
        ChessEvent newEvent = createEvent(LocalDate.of(2025, 1, 11), EventCategory.WORLD, 2);

        Assertions.assertDoesNotThrow(() -> algorithm.validatePeriodicityEvents(newEvent, previous, 30));
    }

    // Distinta categoría (misma federación y pocos días) -> sin excepción
    @Test
    public void differentCategoriesDoNotThrow() {
        ChessEvent previous = createEvent(LocalDate.of(2025, 1, 1), EventCategory.WORLD, 1);
        ChessEvent newEvent = createEvent(LocalDate.of(2025, 1, 11), EventCategory.NATIONAL, 1);

        Assertions.assertDoesNotThrow(() -> algorithm.validatePeriodicityEvents(newEvent, previous, 30));
    }

    // This method should not be modified
    public void setAlgorithm(PeriodicityEventsAlgorithm algorithm) {
        this.algorithm = algorithm;
    }

    // We provide this method so that you can use it in your tests to create
    // ChessEvent instances easily.
    private ChessEvent createEvent(LocalDate date, EventCategory category, Integer federationId) {
        Federation f1 = new Federation();
        f1.setId(federationId);
        ChessEvent ev = new ChessEvent();
        ev.setDate(date);
        ev.setCategory(category);
        ev.setOrganizedBy(f1);
        return ev;
    }

}
