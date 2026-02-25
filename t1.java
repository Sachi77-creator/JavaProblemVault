class A extends Thread
{
    A()
    {
        this.setName("Worker-1");
        this.setPriority(Thread.MAX_PRIORITY);
    }
    public void run()
    {
        for(int i=0;i<5;i++)
        {
            System.out.println("Thread Name:"+this.getName());
            System.out.println("Priority:"+this.getPriority());
        }
    }
}
public class t1
{
    public static void main(String[] args) {
        A obj=new A();
        obj.start();
    }
}

