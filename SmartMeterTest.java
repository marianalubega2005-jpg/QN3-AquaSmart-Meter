package qn3_aquasmart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensClosedValve() {
        // Initialize a meter with zero balance so the valve starts off closed
        SmartMeter meter = new SmartMeter("M-101", 0.0);
        assertFalse(meter.isValveOpen());

        // Load a token worth 5000 UGX
        meter.loadToken(5000.0);

        // Verify that the credit updated and the valve automatically flipped back to open
        assertEquals(5000.0, meter.getCreditBalance(), 0.001);
        assertTrue(meter.isValveOpen());
    }

    @Test
    public void testConsumptionBeyondCreditClosesValve() {
        // Create a meter with 100 UGX balance, which pays for exactly 2 litres
        SmartMeter meter = new SmartMeter("M-102", 100.0);
        assertTrue(meter.isValveOpen());

        // Attempt to consume 3 litres, which costs 150 UGX and exceeds the balance
        boolean transactionResult = meter.recordConsumption(3.0);

        // Verify that the transaction failed, balance dropped to zero, and the valve shut down
        assertFalse(transactionResult);
        assertEquals(0.0, meter.getCreditBalance(), 0.001);
        assertFalse(meter.isValveOpen());
    }
}