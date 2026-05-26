class Company {
    int item;
    synchronized void produce(int item) {
        this.item = item;
        System.out.println("Produced : " + item);
        notify();
    }
    synchronized void consume() {
        System.out.println("Consumed : " + item);
        try {
            wait();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
class Producer extends Thread {
    Company c;
    Producer(Company c) {
        this.c = c;
    }
    public void run() {
        for (int i = 1; i <= 5; i++) {
            c.produce(i);
        }
    }
}
class Consumer extends Thread {
    Company c;
    Consumer(Company c) {
        this.c = c;
    }
    public void run() {
        for (int i = 1; i <= 5; i++) {
            c.consume();
        }
    }
}
class Main {
    public static void main(String[] args) {
        Company obj = new Company();
        Producer p = new Producer(obj);
        Consumer c = new Consumer(obj);
        p.start();
        c.start();
    }
}