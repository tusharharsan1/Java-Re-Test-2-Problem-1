package com.library.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class MagazineItem extends LibraryItem {

    @JsonCreator
    public MagazineItem(@JsonProperty("overdueDays") int overdueDays) {
        super(overdueDays);
    }

    @Override
    public double getFinePerDay() {
        return 1.0;
    }
}
