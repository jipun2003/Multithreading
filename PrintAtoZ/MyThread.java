class MyThread implements Runnable {
    public void run(){
        for(char a = 'A'; a <= 'Z'; a++){
            System.out.println(a);
        }
    }
    public static void main (String []args){
        MyThread t1 = new MyThread();
        Thread t2 = new Thread(t1);
        t2.start();
    }  
}
