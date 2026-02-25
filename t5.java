class thread1 extends Thread
{
    thread1()
    {
        this.setName("First Thread");
        this.setPriority(Thread.MIN_PRIORITY);
    }
    public void run()
    {
        for(int i=0;i<5;i++)
        {
            System.out.println("Thread Name:"+this.getName()+" , "+"Thread Priority:"+this.getPriority());
        }
        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
}
class thread2 extends Thread
{
    thread2()
    {
        this.setName("Second Thread");
        this.setPriority(Thread.MAX_PRIORITY);
    }
    public void run()
    {
        for(int i=0;i<5;i++)
        {
            System.out.println("Thread Name:"+this.getName()+" , "+"Thread Priority:"+this.getPriority());
        }
        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
          System.out.println(e);
        }
    }
}
public class t5 {
    public static void main(String[] args) {
        thread1 th=new thread1();
        thread2 the=new thread2();
        th.start();
        the.start();
    }
}
