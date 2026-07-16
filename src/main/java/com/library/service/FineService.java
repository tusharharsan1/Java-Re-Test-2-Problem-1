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

    // TODO 1: void addItem(LibraryItem item)
    //         - Put the item in the map, keyed by its itemId.

    // TODO 2: List<LibraryItem> getBorrowedItems()
    //         - Use Streams to return items that are NOT yet returned.

    // TODO 3: double getTotalOutstandingFine()
    //         - Use Streams to sum calculateFine() over all NOT-returned items.

    // TODO 4: void returnItem(String itemId)
    //         - Look up by id. If not found -> throw ItemNotFoundException.
    //         - Otherwise mark it returned.

    // TODO 5: long countBorrowedOfType(Class<? extends LibraryItem> type)
    //         - Use Streams to count NOT-returned items of the given type.
    //         (Hint: type.isInstance(item))
}
