public class VirtualThreadsExample {

    public static void main(String[] args) {

        long startTime =
                System.currentTimeMillis();

        for (int i = 1; i <= 100000; i++) {

            int task = i;

            Thread.startVirtualThread(() -> {

                System.out.println(
                        "Virtual Thread " + task
                );
            });
        }

        long endTime =
                System.currentTimeMillis();

        System.out.println(
                "Time Taken: "
                        + (endTime - startTime)
                        + " ms"
        );
    }
}