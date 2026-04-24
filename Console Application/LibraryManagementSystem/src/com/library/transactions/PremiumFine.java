package com.library.transactions;

public class PremiumFine implements FineStrategy {

    @Override
    public int calculateFine(int daysLate) {
        if (daysLate > 15) {
            return (daysLate - 15) * 2;
        }
        return 0;
    }
}
