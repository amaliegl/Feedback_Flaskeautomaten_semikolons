public class Splitter implements Runnable {
    private final Buffer inputBuffer;
    private final Buffer beerBuffer;
    private final Buffer sodaBuffer;

    public Splitter(Buffer inputBuffer, Buffer beerBuffer, Buffer sodaBuffer) {
        this.inputBuffer = inputBuffer;
        this.beerBuffer = beerBuffer;
        this.sodaBuffer = sodaBuffer;
    }

    @Override
    public void run() {
        while (true) {
            sleepForMilliseconds(500);

            if (inputBuffer.isEmpty()) {
               handleEmptyInputBuffer();
            }

            //Below is related to the following in Consumer: Before this check it occurred that this thread would be awoken from its wait() and try to move beverages from an empty list
            if (!inputBuffer.isEmpty()) {
                handleNotEmptyInputBuffer();
            }

        }
    }

    private void sleepForMilliseconds(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void handleEmptyInputBuffer() {
        inputBuffer.notifyFillerSignalObject();
        beerBuffer.notifyConsumerSignalObject();
        sodaBuffer.notifyConsumerSignalObject();
        inputBuffer.waitConsumerSignalObject();
    }

    private void handleNotEmptyInputBuffer() {
        String beverage = inputBuffer.remove();
        addToBuffer(beverage);
    }

    public void addToBuffer(String beverage) {
        String beverageBuffer;
        if (beverage.contains("Beer")) {
            beverageBuffer = "Beer";
            beerBuffer.add(beverage);
        } else {
            beverageBuffer = "Soda";
            sodaBuffer.add(beverage);
        }
        System.out.println("-- Sending to " + beverageBuffer + "Buffer: " + beverage);
    }
}
