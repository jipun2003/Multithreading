class MyThread extends Thread{
    public void run(){
        if(Thread.currentThread().isDaemon()){
                System.out.println("Daemon Thread is running ");
            } else {
                System.out.println("User Thread is running ");
            }
        }
        public static void main(String []args){
            MyThread t1 = new MyThread();
            t1.setDaemon(true);
            t1.start();
            System.out.println("Main Thread ");
        }
    }
