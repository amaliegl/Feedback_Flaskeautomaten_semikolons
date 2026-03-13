public class Main {
    public static void main(String[] args) {
        int bufferSize = 10;
        Buffer beerAndSodaBuffer = new Buffer(bufferSize);
        Buffer beerBuffer = new Buffer(bufferSize);
        Buffer sodaBuffer = new Buffer(bufferSize);

        Thread producer = new Thread(new Producer(beerAndSodaBuffer));
        Thread consumerSplitter = new Thread(new Splitter(beerAndSodaBuffer, beerBuffer, sodaBuffer));
        Thread beerConsumer = new Thread(new Consumer("Jonathan", beerBuffer));
        Thread sodaConsumer = new Thread(new Consumer("Susanne", sodaBuffer));
        try {
            producer.start();
            consumerSplitter.start();
            beerConsumer.start();
            sodaConsumer.start();
        } catch (Exception e){
            System.out.println("ERROR!" + e);
        }
    }
}