package com.library.transactions;
public class FineStrategy {
    public int calculateFine(int daysLate) {
        if (daysLate > 15) {
            return (daysLate - 15) * 5;
        }
        return 0;
    }
}