package com.library.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.library.exception.InvalidOverdueDaysException;

import java.util.Objects;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = BookItem.class, name = "book"),
        @JsonSubTypes.Type(value = MagazineItem.class, name = "magazine"),
        @JsonSubTypes.Type(value = DvdItem.class, name = "dvd")
})
public abstract class LibraryItem implements Returnable {

    private static int counter = 0;

    private final String itemId;
    private int overdueDays;
    private boolean returned;

    public LibraryItem(int overdueDays) {
        if (overdueDays < 0) {
            throw new InvalidOverdueDaysException("Overdue days cannot be negative");
        }
        counter++;
        this.itemId = "L-" + counter;
        this.overdueDays = overdueDays;
        this.returned = false;
    }

    public abstract double getFinePerDay();

    public double calculateFine() {
        return overdueDays * getFinePerDay();
    }

    public void setOverdueDays(int overdueDays) {
        if (overdueDays < 0) {
            throw new InvalidOverdueDaysException("Overdue days cannot be negative");
        }
        this.overdueDays = overdueDays;
    }

    @Override
    public void markReturned() {
        this.returned = true;
    }

    public String getItemId() {
        return itemId;
    }

    public int getOverdueDays() {
        return overdueDays;
    }

    public boolean isReturned() {
        return returned;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LibraryItem that = (LibraryItem) o;
        return Objects.equals(itemId, that.itemId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemId);
    }
}
