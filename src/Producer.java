public class Producer implements Runnable {
    private int counter;
    private final Buffer buffer;

    public Producer(Buffer buffer) {
        this.buffer = buffer;

    }

    @Override
    public void run() {
        while (true) {
            sleepForMilliseconds(500);

            if (buffer.isFull()) {
                handleFullBuffer();
            }
            addRandomBeverage();
        }
    }
    
    public String makeRandomBeerOrSoda() {
        double randomNumber = Math.random() * 4;
        if (randomNumber > 2) {
            return setBeverageCounterName("Soda");
        } else {
            return setBeverageCounterName("Beer");
        }
    }

    private String setBeverageCounterName(String beverage) {
        String beverageCounterName = beverage + " " + counter;
        counter++;
        return beverageCounterName;
    }

    private void sleepForMilliseconds(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void handleFullBuffer() {
        buffer.notifyConsumerSignalObject();
        buffer.waitFillerSignalObject();
    }

    private void addRandomBeverage() {
        String beverage = makeRandomBeerOrSoda();
        buffer.add(beverage);
        System.out.println("Adding " + beverage);
    }
}
