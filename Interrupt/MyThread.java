class MyThread extends Thread {
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                System.out.println(i);
                Thread.sleep(3000);
            }
        }
        catch (InterruptedException e) {
            System.out.println("Thread Interrupted");
        }
    }
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
        t1.interrupt(); 
    }
}