import java.util.ArrayList;
import java.util.List;

public class Buffer {
    private final List<String> queue = new ArrayList<>();
    private final int maxSize;
    private final Object fillerSignalObject = new Object(); //used to .wait() and .notify() on
    private final Object consumerSignalObject = new Object();


    public Buffer(int maxSize) {
        this.maxSize = maxSize;
    }

    public synchronized void add(String beverage) {
        queue.add(beverage);
    }

    public String remove() {
        String beverage = queue.getFirst();
        queue.removeFirst();
        return beverage;
    }

    public void waitFillerSignalObject() {
        synchronized (fillerSignalObject) {
            try {
                fillerSignalObject.wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void waitConsumerSignalObject() {
        synchronized (consumerSignalObject){
            try {
                consumerSignalObject.wait();
            } catch (InterruptedException e){
                throw new RuntimeException(e);
            }
        }
    }

    public void notifyConsumerSignalObject() {
        synchronized (consumerSignalObject) {
            consumerSignalObject.notify();
        }
    }

    public void notifyFillerSignalObject() {
        synchronized (fillerSignalObject) {
            fillerSignalObject.notify();
        }
    }

    public boolean isFull() {
        return queue.size() == maxSize;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}
