class B implements Runnable
{
    Thread current=Thread.currentThread(); 
    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            System.out.println("Number:"+ i +","+"Thread-Name:"+current.getName());
        }
    }
}
public class t2 {
    public static void main(String[] args) {
        B obj=new B();
        Thread t=new Thread(obj);
        t.setName("Runnable-Thread");
        t.setPriority(Thread.MIN_PRIORITY);
        t.start();
    }
}
