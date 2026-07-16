# Library Fine Calculator

## Problem Statement

You are building the core backend for a public library system. Members borrow items — books, magazines, and DVDs. Each item type charges a different fine per day when returned late. The system tracks all borrowed items, computes fines dynamically using polymorphism, and lets items be returned (marked as returned) so they stop accruing fines.

An item operation touches the in-memory repository and uses streams to filter and compute totals. Charging the wrong fine rate or allowing negative overdue days must never occur.

## Tasks and What to Implement

### Task 1 — Core Item Models & Inheritance
You need to complete `LibraryItem` and its subclasses (`BookItem`, `MagazineItem`, `DvdItem`). 

You must implement the following:
*   **Static Counter**: Generate a unique `itemId` using a static counter formatted as "L-1", "L-2", etc.
*   **Validation**: Throw an `InvalidOverdueDaysException` if `overdueDays` is negative during construction or via setter.
*   **Polymorphic Rates**: Override `getFinePerDay()` to return `2.0` for books, `1.0` for magazines, and `5.0` for DVDs.
*   **Fine Calculation**: Implement `calculateFine()` in the parent class using polymorphic dispatch (`overdueDays * finePerDay`).
*   **Equality**: Ensure equality (`equals` and `hashCode`) between two items is determined strictly by their `itemId`.

### Task 2 — Business Logic & Streams
Complete the methods in `FineService` (`@Service` annotation is already provided). 

You must implement the following:
*   **Add Item**: Add borrowed items to the internal map (`addItem`).
*   **Filter Items**: Use Java Streams to return only items that are still borrowed (not returned) (`getBorrowedItems`).
*   **Calculate Total Fine**: Use Java Streams to calculate the total outstanding fine across all still-borrowed items (`getTotalOutstandingFine`).
*   **Return Item**: Mark an item as returned by looking up its ID. If not found, throw an `ItemNotFoundException` (`returnItem`).
*   **Count by Type**: Use Java Streams to count still-borrowed items of a specific class type (`countBorrowedOfType`).

### Task 3 — Controller Delegation
Complete the methods in `FineController` (The `@RestController`, `@RequestMapping`, dependency injection, and endpoint annotations are already provided). 

You must implement the following:
*   **Delegation**: Delegate all the endpoint methods (`addItem`, `getBorrowedItems`, `getTotalOutstandingFine`, `returnItem`, `countBorrowedOfType`) to the injected `FineService` and return the result where applicable.

## Constraints
*   `overdueDays` cannot be negative.
*   Item ID format must strictly be `L-X` where X is an incrementing integer starting from 1.
*   Do not use raw loops for `FineService` methods that involve filtering or aggregating; you must use Java Streams.
*   Equality between two library items is strictly based on their generated `itemId`.
