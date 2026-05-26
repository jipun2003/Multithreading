class MyThread extends Thread{
    public void run(){
        for(int i = 1; i <= 10; i++){
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }
    public static void main(String[] args){
        MyThread t1 = new MyThread();
        System.out.println("Run Method ");
        t1.run();
        System.out.println("Start Method ");
        t1.start();
    }
    }
