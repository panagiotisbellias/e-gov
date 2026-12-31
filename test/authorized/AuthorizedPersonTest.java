package authorized;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AuthorizedPersonTest {

    @Test
    void shouldCreateAuthorizedPersonWithValidData() {
        AuthorizedPerson person = new AuthorizedPerson(1, "John Doe", "JOHNDOE");

        assertNotNull(person);
        assertEquals("John Doe", person.getFullName());
        assertEquals("JOHNDOE", person.getIdentityCard());
    }

    @Test
    void shouldReturnFullName() {
        AuthorizedPerson person = new AuthorizedPerson(1, "John Doe", "JOHNDOE");

        assertEquals("John Doe", person.getFullName());
    }

    @Test
    void givenValidNames_whenCreatingPerson_thenFieldsAreSet() {
        AuthorizedPerson person = new AuthorizedPerson(1, "John Doe", "JOHNDOE");

        assertAll(
                () -> assertEquals(1, person.getTaxIdentificationNumber()),
                () -> assertEquals("John Doe", person.getFullName()),
                () -> assertEquals("JOHNDOE", person.getIdentityCard())
        );
    }

    @Test
    void createOneReadsTheFullNameAfterTheNumericIdAndLeavesTheNextLine() {
        try (Scanner input = new Scanner("123\nAlex Taylor Smith\nID 42\nnext\n")) {
            AuthorizedPerson person = AuthorizedPerson.createOne(input);

            assertTrue(person.isValid());
            assertTrue(person.matchesTaxId(123));
            assertFalse(person.matchesTaxId(124));
            assertEquals("Alex Taylor Smith (ID 42)", person.getDisplayName());
            assertEquals("next", input.nextLine());
        }
    }

    @Test
    void validationRequiresPositiveTaxIdAndBothTextFields() {
        assertFalse(new AuthorizedPerson(0, "Alex", "ID").isValid());
        assertFalse(new AuthorizedPerson(-1, "Alex", "ID").isValid());
        assertFalse(new AuthorizedPerson(1, null, "ID").isValid());
        assertFalse(new AuthorizedPerson(1, "", "ID").isValid());
        assertFalse(new AuthorizedPerson(1, "Alex", null).isValid());
        assertFalse(new AuthorizedPerson(1, "Alex", "").isValid());
    }
}
