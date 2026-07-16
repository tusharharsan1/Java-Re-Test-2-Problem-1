package com.library.controller;

import com.library.model.LibraryItem;
import com.library.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    private final FineService fineService;

    @Autowired
    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @PostMapping("/add")
    public void addItem(@RequestBody LibraryItem item) {
        // TODO 1: delegate to fineService.addItem
    }

    @GetMapping("/borrowed")
    public List<LibraryItem> getBorrowedItems() {
        // TODO 2: delegate to fineService.getBorrowedItems and return the result
        return null; // Replace with actual delegation
    }

    @GetMapping("/total-fine")
    public double getTotalOutstandingFine() {
        // TODO 3: delegate to fineService.getTotalOutstandingFine and return the result
        return 0.0; // Replace with actual delegation
    }

    @PostMapping("/return/{itemId}")
    public void returnItem(@PathVariable String itemId) {
        // TODO 4: delegate to fineService.returnItem
    }

    @GetMapping("/count")
    public long countBorrowedOfType(@RequestParam Class<? extends LibraryItem> type) {
        // TODO 5: delegate to fineService.countBorrowedOfType and return the result
        return 0; // Replace with actual delegation
    }
}
