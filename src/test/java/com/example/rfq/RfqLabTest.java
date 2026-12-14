package com.example.rfq;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RfqLabTest {

    @Test
    void calculatesDifferenceBetweenTwoQuotesSecondIsHigh() {
        int firstQuoteInCents = 10_125;
        int secondQuoteInCents = 10_150;

        assertEquals(25, QuoteMath.differenceInCents(firstQuoteInCents, secondQuoteInCents));
    }

    @Test
    void calculatesDifferenceBetweenTwoQuotesSecondIsLess() {
        int firstQuoteInCents = 10_125;
        int secondQuoteInCents = 10_124;

        assertEquals(-1, QuoteMath.differenceInCents(firstQuoteInCents, secondQuoteInCents));
    }

    @Test
    void calculatesDifferenceBetweenTwoQuotesSecondIsEqual() {
        int firstQuoteInCents = 10_125;
        int secondQuoteInCents = 10_125;

        assertEquals(0, QuoteMath.differenceInCents(firstQuoteInCents, secondQuoteInCents));
    }

}