public class MyThread extends Thread {
    public void run(){
        for (int i = 0; i <= 10; i++){
            System.out.println("Chilled Thread : " + i);
        }
    }
    public static void main(String []args){
        MyThread t1 = new MyThread();
        t1.start();
        try {
            t1.join();
        } catch (Exception e) {
            System.out.println(e);
        }
        for (int i = 0; i <= 10; i++){
            System.out.println("Main Thread : " + i);
        }
    }
}