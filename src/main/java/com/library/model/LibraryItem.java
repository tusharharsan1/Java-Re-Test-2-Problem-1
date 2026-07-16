package com.library.model;

import com.library.exception.InvalidOverdueDaysException;

public abstract class LibraryItem implements Returnable {

    // TODO 1: Static counter (shared by all items), starting at 0.

    // TODO 2: Fields:
    //         - itemId : String, permanent
    //         - overdueDays : int
    //         - returned : boolean (a new borrowed item starts NOT returned)

    // TODO 3: Constructor(overdueDays)
    //         - If overdueDays < 0 -> throw InvalidOverdueDaysException.
    //         - Increment counter, build itemId as "L-1", "L-2", ...
    //         - Set overdueDays, mark as not returned.

    // TODO 4: Abstract method: public abstract double getFinePerDay();

    // TODO 5: public double calculateFine()
    //         - Return overdueDays * getFinePerDay(). Use polymorphism.

    // TODO 6: public void setOverdueDays(int overdueDays)
    //         - If negative -> throw InvalidOverdueDaysException, else update.

    // TODO 7: Implement markReturned() -> returned = true.

    // TODO 8: Getters for itemId, overdueDays, and isReturned().

    // TODO 9: Override equals() and hashCode() based ONLY on itemId.
}
