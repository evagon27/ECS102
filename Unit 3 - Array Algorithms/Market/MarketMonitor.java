// 1. You found the highest, lowest, and average price of a stream that never ends, without an array. Explain how that is possible.
// Answer: Each tick gives the variables the info they need from the running feed, which makes it so old prices never need to be stored as they do not have an impact on the running variables.
// 2. A classmate initializes lowestPrice = 0 in the constructor and has no first-tick case. What will their program print for Low, and why?
// Answer: It will pring 0.00 for low because the price from the feed will never be below 0.00.
// 3. What happens if you forget to read the next line at the bottom of the loop in MonitorRunner?
// Answer: The same data will be processed forever causing the loop to never end and the values to never change.
// 4. Why are currentPrice, highestPrice, and the others instance variables instead of local variables inside processTick?
// Answer: These variables have to keep their values between each call to make accurate changes, which local variables do not do and reset each time processTick runs.
// 5. Could you find the median price this way, with only tracking variables? Why or why not?
// Answer: No, because a median requires every single price to be stored in order to find the middle value, which our system does not do.


public class MarketMonitor {
    private double currentPrice;
    private double tickChange;
    private double highestPrice;
    private double lowestPrice;
    private int totalTicks;
    private double priceSum;

    public MarketMonitor() {
        totalTicks = 0;
        currentPrice = 0;
        tickChange = 0;
        highestPrice = 0;
        lowestPrice = 0;
        priceSum = 0;
    }

    public void processTick(double price) {
        if (totalTicks > 0) {
            tickChange = price - currentPrice;
        }

        currentPrice = price;
        totalTicks += 1;
        priceSum += currentPrice;

        if (totalTicks == 1) {
            highestPrice = currentPrice;
            lowestPrice = currentPrice;
        }
        else if (currentPrice > highestPrice) {
            highestPrice = currentPrice;
        }
        else if (currentPrice < lowestPrice) {
            lowestPrice = currentPrice;
        }
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getHighestPrice() {
        return highestPrice;
    }
    
    public double getLowestPrice() {
        return lowestPrice;
    }

    public int totalTicks() {
        return totalTicks;
    }

    public double getAveragePrice() {
        if (totalTicks == 0) {
            return 0.0;
        }
        return priceSum / totalTicks;
    }

    public String toString() {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}