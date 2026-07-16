package com.library.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DvdItem extends LibraryItem {

    @JsonCreator
    public DvdItem(@JsonProperty("overdueDays") int overdueDays) {
        super(overdueDays);
    }

    @Override
    public double getFinePerDay() {
        return 5.0;
    }
}
