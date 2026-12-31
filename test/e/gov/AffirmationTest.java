package e.gov;

import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

    @ParameterizedTest
    @CsvSource({"1, Receipt", "2, Deposit", "3, Signature"})
    void givenReasonCode_whenCreatingAuthorization_thenSetsReason(int reasonCode, String expectedReason) {
        String input = "123\nJane Doe\n6900000000\nID1\nBank\nText\nYES\n456\nJohn Doe\nID2\n" + reasonCode + "\n";

        Affirmation document = Affirmation.createOne(1, new Scanner(input));

        assertEquals("Authorization", document.getDocumentKind());
        assertEquals(expectedReason, ((Authorization) document).getAuthorizationReason());
    }

    @Test
    void givenTooLongValues_whenCreatingAffirmation_thenAsksAgain() {
        String input = "123\nJane Doe\n6900000000\nID1\n1234567890123\n123456789012\n"
                + "1234567890123456\n123456789012345\nno\n";

        Affirmation document = Affirmation.createOne(1, new Scanner(input));

        assertEquals("Affirmation", document.getDocumentKind());
        assertEquals("123456789012", document.getDepositor());
        assertEquals("123456789012345", document.getStatementText());
    }
}
