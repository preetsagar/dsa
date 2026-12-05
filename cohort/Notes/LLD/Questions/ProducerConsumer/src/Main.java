public class Main {
    public static void main(String[] args) {
        SharedBuffer sharedBuffer = new SharedBuffer();

        Thread producer = new Thread(sharedBuffer::produce, "Producer");
        Thread consumer = new Thread(sharedBuffer::consume, "Consumer");

        consumer.start();

        try{
            Thread.sleep(500);
        } catch (InterruptedException _){}
        producer.start();

    }
}
