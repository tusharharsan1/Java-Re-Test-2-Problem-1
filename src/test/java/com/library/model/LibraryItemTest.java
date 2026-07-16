package com.library.model;

import com.library.exception.InvalidOverdueDaysException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryItemTest {

    @Test
    void testItemCreationAndCounter() {
        BookItem book = new BookItem(5);
        assertTrue(book.getItemId().startsWith("L-"));
        assertEquals(5, book.getOverdueDays());
        assertFalse(book.isReturned());
    }

    @Test
    void testStaticCounterIncrementsCorrectly() {
        // Anti-bypass: Ensure the static counter increments accurately
        BookItem b1 = new BookItem(1);
        MagazineItem m1 = new MagazineItem(1);
        
        int id1 = Integer.parseInt(b1.getItemId().replace("L-", ""));
        int id2 = Integer.parseInt(m1.getItemId().replace("L-", ""));
        
        assertEquals(1, id2 - id1, "Static counter must increment by exactly 1 for each new item");
    }

    @Test
    void testNegativeOverdueDaysThrowsException() {
        assertThrows(InvalidOverdueDaysException.class, () -> new BookItem(-1));
        
        BookItem book = new BookItem(2);
        assertThrows(InvalidOverdueDaysException.class, () -> book.setOverdueDays(-5));
    }

    @Test
    void testFineCalculation() {
        assertEquals(10.0, new BookItem(5).calculateFine()); // 5 * 2.0
        assertEquals(5.0, new MagazineItem(5).calculateFine()); // 5 * 1.0
        assertEquals(25.0, new DvdItem(5).calculateFine()); // 5 * 5.0
    }

    @Test
    void testMarkReturned() {
        BookItem book = new BookItem(3);
        book.markReturned();
        assertTrue(book.isReturned());
    }
    
    @Test
    void testEqualityStrictlyOnItemId() {
        BookItem book1 = new BookItem(3);
        BookItem book2 = new BookItem(3);
        assertNotEquals(book1, book2); // Different IDs
    }
}