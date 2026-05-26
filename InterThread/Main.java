class Demo {
    synchronized void display() {
        System.out.println("Thread is waiting...");
        try {
            wait();
        }
        catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Thread resumed");
    }
    synchronized void show() {
        System.out.println("notifyAll() called");
        notifyAll();
    }
}
class MyThread1 extends Thread {
    Demo d;
    MyThread1(Demo d) {
        this.d = d;
    }
    public void run() {
        d.display();
    }
}
class MyThread2 extends Thread {
    Demo d;
    MyThread2(Demo d) {
        this.d = d;
    }
    public void run() {
        d.show();
    }
}
class Main {
    public static void main(String[] args) {
        Demo obj = new Demo();
        MyThread1 t1 = new MyThread1(obj);
        MyThread2 t2 = new MyThread2(obj);
        t1.start();
        try {
            Thread.sleep(1000);
        }
        catch (Exception e) {
            System.out.println(e);
        }
        t2.start();
    }
}