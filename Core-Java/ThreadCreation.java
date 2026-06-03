class MessageThread extends Thread {

    private String message;

    MessageThread(String message) {
        this.message = message;
    }

    public void run() {

        for (int i = 1; i <= 5; i++) {
            System.out.println(message);
        }
    }
}

public class ThreadCreation {

    public static void main(String[] args) {

        MessageThread thread1 =
                new MessageThread("Thread 1 Running");

        MessageThread thread2 =
                new MessageThread("Thread 2 Running");

        thread1.start();
        thread2.start();
    }
}

