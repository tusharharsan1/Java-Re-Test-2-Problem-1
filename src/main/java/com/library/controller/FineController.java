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
        fineService.addItem(item);
    }

    @GetMapping("/borrowed")
    public List<LibraryItem> getBorrowedItems() {
        return fineService.getBorrowedItems();
    }

    @GetMapping("/total-fine")
    public double getTotalOutstandingFine() {
        return fineService.getTotalOutstandingFine();
    }

    @PostMapping("/return/{itemId}")
    public void returnItem(@PathVariable String itemId) {
        fineService.returnItem(itemId);
    }

    @GetMapping("/count")
    public long countBorrowedOfType(@RequestParam Class<? extends LibraryItem> type) {
        return fineService.countBorrowedOfType(type);
    }
}
