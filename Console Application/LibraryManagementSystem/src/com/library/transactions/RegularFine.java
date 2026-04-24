package com.library.transactions;

public class RegularFine implements FineStrategy {

    @Override
    public int calculateFine(int daysLate) {
        if (daysLate > 15) {
            return (daysLate - 15) * 5;
        }
        return 0;
    }
}
