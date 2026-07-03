package qn3_aquasmart;

public class SmartMeterDriver {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   AQUASMART PREPAID WATER METER TESTING SUITE    ");
        System.out.println("==================================================\n");

        // 1. Initialize a new meter with UGX 150 balance (pays for exactly 3 Litres)
        System.out.println("--- Scenario 1: Device Initialization ---");
        SmartMeter meter = new SmartMeter("KIS-MTR-099", 150.0);
        System.out.println("Meter ID Configured    : " + meter.getMeterId());
        System.out.println("Opening Credit Balance : UGX " + meter.getCreditBalance());
        System.out.println("Initial Valve Status   : " + (meter.isValveOpen() ? "OPEN (Flow Allowed)" : "SHUT (Flow Blocked)"));

        // 2. Consume water safely within budget limits (1.5 Litres costs UGX 75)
        System.out.println("\n--- Scenario 2: Normal Safe Water Consumption ---");
        System.out.println("Attempting to draw 1.5 Litres of water...");
        boolean firstDraw = meter.recordConsumption(1.5);
        System.out.println("Dispensation Result    : " + (firstDraw ? "SUCCESS" : "FAILED"));
        System.out.println("Remaining Balance      : UGX " + meter.getCreditBalance());
        System.out.println("Current Valve Status   : " + (meter.isValveOpen() ? "OPEN" : "SHUT"));

        // 3. Attempt to draw water past available balance to trigger the automatic shutoff
        // Balance is currently UGX 75. 2 Litres costs UGX 100, which will exceed it.
        System.out.println("\n--- Scenario 3: Balance Exhaustion & Auto-Shutoff ---");
        System.out.println("Attempting to draw 2.0 Litres of water...");
        boolean secondDraw = meter.recordConsumption(2.0);
        System.out.println("Dispensation Result    : " + (secondDraw ? "SUCCESS" : "FAILED (Insufficient Credit)"));
        System.out.println("Remaining Balance      : UGX " + meter.getCreditBalance());
        System.out.println("Current Valve Status   : " + (meter.isValveOpen() ? "OPEN" : "SHUT (Valve Automatically Closed)"));

        // 4. Test water drawing while valve is closed to ensure safety rules hold
        System.out.println("\n--- Scenario 4: Attempting to Draw Water While Blocked ---");
        System.out.println("Attempting to draw another 0.5 Litres with a shut valve...");
        boolean blockedDraw = meter.recordConsumption(0.5);
        System.out.println("Dispensation Result    : " + (blockedDraw ? "SUCCESS" : "FAILED (Valve is locked out)"));

        // 5. Simulate a customer loading a mobile money token to restore service
        System.out.println("\n--- Scenario 5: Loading a Top-Up Token ---");
        System.out.println("Customer loads a token valued at UGX 2,500...");
        double updatedBalance = meter.loadToken(2500.0);
        System.out.println("New System Balance     : UGX " + updatedBalance);
        System.out.println("Current Valve Status   : " + (meter.isValveOpen() ? "OPEN (Valve Re-opened Automatically)" : "SHUT"));

        System.out.println("\n==================================================");
        System.out.println("      AQUASMART SIMULATION COMPLETED SAFELY       ");
        System.out.println("==================================================");
    }
}