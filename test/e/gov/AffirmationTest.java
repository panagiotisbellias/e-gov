package e.gov;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AffirmationTest {

    @Test
    void shouldBeValidWhenStatementIsProvided() {
        Affirmation affirmation = new Affirmation();
        affirmation.setStatementText("I declare this is true");
        assertTrue(affirmation.isValid());
    }

    @Test
    void shouldBeInvalidWhenStatementIsEmpty() {
        Affirmation affirmation = new Affirmation();

        assertFalse(affirmation.isValid());
    }

    @Test
    void givenEmptyStatement_whenValidating_thenReturnsFalse() {
        Affirmation affirmation = new Affirmation(0, 0, "", "", "", "", 0);

        assertFalse(affirmation.isValid());
    }

    @Test
    void givenWhitespaceOnlyStatement_whenValidating_thenReturnsFalse() {
        Affirmation affirmation = new Affirmation(0, 0, "   ", "   ", "   ", "   ", 0);

        assertFalse(affirmation.isValid());
    }

    @Test
    void givenNullStatement_whenValidating_thenReturnsFalse() {
        Affirmation affirmation = new Affirmation(0, 0, null, null, null, null, 0);

        assertFalse(affirmation.isValid());
    }

    @Test
    void searchingSkipsNullEntriesAndKeepsMatchingDocumentsInOrder() {
        Affirmation first = new Affirmation();
        first.setUniqueCode(42);
        Affirmation other = new Affirmation();
        other.setUniqueCode(24);
        Affirmation last = new Affirmation();
        last.setUniqueCode(42);

        try (Scanner input = new Scanner("42")) {
            List<Affirmation> results = Affirmation.searching(Arrays.asList(first, null, other, last), input);

            assertEquals(2, results.size());
            assertSame(first, results.get(0));
            assertSame(last, results.get(1));
        }
    }

    @Test
    void searchingReturnsNoMatchesForMissingCodeOrNullCollection() {
        Affirmation document = new Affirmation();
        document.setUniqueCode(42);

        try (Scanner input = new Scanner("24 42")) {
            assertTrue(Affirmation.searching(List.of(document), input).isEmpty());
            assertTrue(Affirmation.searching(null, input).isEmpty());
        }
    }
}
