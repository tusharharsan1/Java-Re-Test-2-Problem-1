package com.library.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class BookItem extends LibraryItem {

    @JsonCreator
    public BookItem(@JsonProperty("overdueDays") int overdueDays) {
        super(overdueDays);
    }

    @Override
    public double getFinePerDay() {
        return 2.0;
    }
}
