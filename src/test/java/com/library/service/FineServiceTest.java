package com.library.service;

import com.library.exception.ItemNotFoundException;
import com.library.model.BookItem;
import com.library.model.DvdItem;
import com.library.model.LibraryItem;
import com.library.model.MagazineItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FineServiceTest {

    private FineService fineService;

    @BeforeEach
    void setUp() {
        fineService = new FineService();
    }

    @Test
    void testEmptyMapEdgeCases() {
        // Anti-bypass: Ensure stream operations don't crash when map is empty
        assertEquals(0.0, fineService.getTotalOutstandingFine());
        assertEquals(0, fineService.countBorrowedOfType(BookItem.class));
        assertTrue(fineService.getBorrowedItems().isEmpty());
    }

    @Test
    void testAddAndGetBorrowedItems() {
        BookItem book = new BookItem(3);
        MagazineItem mag = new MagazineItem(2);
        
        fineService.addItem(book);
        fineService.addItem(mag);
        
        List<LibraryItem> borrowed = fineService.getBorrowedItems();
        assertEquals(2, borrowed.size());
        assertTrue(borrowed.contains(book));
        assertTrue(borrowed.contains(mag));
    }

    @Test
    void testGetTotalOutstandingFinePreventsHardcoding() {
        fineService.addItem(new BookItem(5));     // 10.0
        fineService.addItem(new MagazineItem(3)); // 3.0
        
        // First assertion
        assertEquals(13.0, fineService.getTotalOutstandingFine());

        // Anti-bypass: Add another item and assert again to prevent "return 13.0"
        fineService.addItem(new DvdItem(2));      // 10.0
        assertEquals(23.0, fineService.getTotalOutstandingFine());
    }

    @Test
    void testReturnItem() {
        BookItem book = new BookItem(4);
        fineService.addItem(book);
        
        fineService.returnItem(book.getItemId());
        
        assertTrue(book.isReturned());
        assertEquals(0, fineService.getBorrowedItems().size());
        assertEquals(0.0, fineService.getTotalOutstandingFine());
    }

    @Test
    void testReturnItemThrowsNotFound() {
        assertThrows(ItemNotFoundException.class, () -> fineService.returnItem("INVALID-ID"));
    }

    @Test
    void testCountBorrowedOfType() {
        BookItem b1 = new BookItem(2);
        BookItem b2 = new BookItem(4);
        MagazineItem m1 = new MagazineItem(1);

        fineService.addItem(b1);
        fineService.addItem(b2);
        fineService.addItem(m1);
        
        assertEquals(2, fineService.countBorrowedOfType(BookItem.class));
        assertEquals(1, fineService.countBorrowedOfType(MagazineItem.class));
        assertEquals(0, fineService.countBorrowedOfType(DvdItem.class));

        // Anti-bypass: Verify that returning an item removes it from the count stream
        fineService.returnItem(b1.getItemId());
        assertEquals(1, fineService.countBorrowedOfType(BookItem.class), 
            "Count must decrease when an item is marked as returned");
    }
}