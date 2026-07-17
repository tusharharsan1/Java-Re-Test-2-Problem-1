package com.library.service;

import com.library.exception.ItemNotFoundException;
import com.library.model.LibraryItem;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FineService {

    private final Map<String, LibraryItem> items = new HashMap<>();

    public void addItem(LibraryItem item) {
        // TODO 1: Put the item in the map, keyed by its itemId.
    }

    public List<LibraryItem> getBorrowedItems() {
        // TODO 2: Use Streams to return items that are NOT yet returned.
        return null;
    }

    public double getTotalOutstandingFine() {
        // TODO 3: Use Streams to sum calculateFine() over all NOT-returned items.
        return 0.0;
    }

    public void returnItem(String itemId) {
        // TODO 4: Look up by id. If not found -> throw ItemNotFoundException.
        //         Otherwise mark it returned.
    }

    public long countBorrowedOfType(Class<? extends LibraryItem> type) {
        // TODO 5: Use Streams to count NOT-returned items of the given type.
        //         (Hint: type.isInstance(item))
        return 0;
    }
}
