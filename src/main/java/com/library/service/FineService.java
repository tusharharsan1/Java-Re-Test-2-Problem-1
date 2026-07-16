package com.library.service;

import com.library.exception.ItemNotFoundException;
import com.library.model.LibraryItem;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FineService {

    private final Map<String, LibraryItem> items = new HashMap<>();

    public void addItem(LibraryItem item) {
        items.put(item.getItemId(), item);
    }

    public List<LibraryItem> getBorrowedItems() {
        return items.values().stream()
                .filter(item -> !item.isReturned())
                .collect(Collectors.toList());
    }

    public double getTotalOutstandingFine() {
        return items.values().stream()
                .filter(item -> !item.isReturned())
                .mapToDouble(LibraryItem::calculateFine)
                .sum();
    }

    public void returnItem(String itemId) {
        LibraryItem item = items.get(itemId);
        if (item == null) {
            throw new ItemNotFoundException("Item with ID " + itemId + " not found.");
        }
        item.markReturned();
    }

    public long countBorrowedOfType(Class<? extends LibraryItem> type) {
        return items.values().stream()
                .filter(item -> !item.isReturned() && type.isInstance(item))
                .count();
    }
}
