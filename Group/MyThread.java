import java.lang.Thread;
public class MyThread extends Thread {
    public void run(){
        Thread t = Thread.currentThread();
        System.out.println("Thread Name: " + t.getName());
        System.out.println("Thread ID: " + t.getId());
        System.out.println("Thread Priority: " + t.getPriority());
        System.out.println("Thread Group: " + t.getThreadGroup().getName());
    }
    public static void main(String[] args){
        MyThread t1 = new MyThread();
         t1.start();
    }
}
