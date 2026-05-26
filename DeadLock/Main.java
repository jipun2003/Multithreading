class MyThread1 extends Thread {
    static String resource1 = "Java";
    static String resource2 = "Thread";
    public void run() {
        synchronized(resource1) {
            System.out.println("Thread 1 locked Resource 1");
            synchronized(resource2) {
                System.out.println("Thread 1 locked Resource 2");
            }
        }
    }
}
class MyThread2 extends Thread {

    public void run() {

        synchronized(MyThread1.resource2) {
            System.out.println("Thread 2 locked Resource 2");
            synchronized(MyThread1.resource1) {
                System.out.println("Thread 2 locked Resource 1");
            }
        }
    }
}
class Main {
    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        MyThread2 t2 = new MyThread2();
        t1.start();
        t2.start();
    }
}