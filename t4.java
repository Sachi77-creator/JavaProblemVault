class MyThread extends Thread {
    public void run() {
        System.out.println("Thread Name: " + this.getName());
        System.out.println("Thread Priority: " + this.getPriority());
    }
}
public class t4 {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        System.out.println("Default-Thread:"+t.getName());
        System.out.println("Default-Priority:"+t.getPriority());
        t.setName("Custom-Thread");
        t.setPriority(Thread.MAX_PRIORITY);
        t.start(); 
    }
}
