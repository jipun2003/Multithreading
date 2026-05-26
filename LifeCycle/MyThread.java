public class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running ");
    }
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        System.out.println("Before Start: " + t1.getState());
        t1.start();
        System.out.println("After Start: " + t1.getState());
    }
}
