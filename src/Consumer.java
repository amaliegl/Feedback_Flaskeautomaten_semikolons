public class Consumer implements Runnable{
    private final String name;
    private final Buffer buffer;

    public Consumer(String name, Buffer buffer){
        this.name = name;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (true) {
            sleepForMilliseconds(500);
            if (buffer.isEmpty()) {
                handleEmptyBuffer();
            }
            //Before this check it occurred that this thread would be awoken from its wait() and try to move beverages from an empty list
            if (!buffer.isEmpty()) {
                handleNotEmptyBuffer();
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

    private void handleEmptyBuffer() {
        buffer.notifyFillerSignalObject();
        buffer.waitConsumerSignalObject();
    }

    private void handleNotEmptyBuffer(){
        String beverage = buffer.remove();
        System.out.println(name + ": Removing " + beverage);
    }
}
