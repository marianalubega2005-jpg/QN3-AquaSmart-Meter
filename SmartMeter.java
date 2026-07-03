package qn3_aquasmart;

public class SmartMeter {
    // Hidden internal states to protect data integrity
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // Constructor to initialize the meter with an initial balance
    public SmartMeter(String meterId, double initialBalance) {
        this.meterId = meterId;
        this.creditBalance = initialBalance;
        // The valve automatically opens if there is money available
        this.valveOpen = initialBalance > 0;
    }

    // Public method to process top-ups using a simulated token value
    public double loadToken(double tokenAmount) {
        if (tokenAmount > 0) {
            this.creditBalance += tokenAmount;
            this.valveOpen = true; // Automatically re-opens the water supply
        }
        return this.creditBalance;
    }

    // Public method to record water flow and manage billing logic
    public boolean recordConsumption(double litres) {
        // Immediate check: if the valve is closed, no water can flow
        if (!this.valveOpen) {
            return false;
        }

        // Calculate the total cost at a flat rate of UGX 50 per litre
        double totalCost = litres * 50.0;

        if (this.creditBalance >= totalCost) {
            // Normal operation: deduct the cost safely
            this.creditBalance -= totalCost;
            return true;
        } else {
            // Exhaustion scenario: consume what is left, empty balance, and shut down
            this.creditBalance = 0.0;
            this.valveOpen = false; // Shuts down the valve immediately
            return false;
        }
    }

    // Clean public getters to check status without direct field access
    public double getCreditBalance() {
        return this.creditBalance;
    }

    public boolean isValveOpen() {
        return this.valveOpen;
    }

    public String getMeterId() {
        return this.meterId;
    }
}