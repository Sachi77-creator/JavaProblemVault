class W extends Thread
{
    W()
    {
        this.setName("T1");
        this.setPriority(Thread.MIN_PRIORITY);
    }
    public void run()
    {
          synchronized (System.out)
          {
          System.out.print("CLASS W:");
          System.out.println("Thread-Name:"+this.getName()+" , "+"Thread-Priority"+this.getPriority());
          } 
    }
}
class X extends Thread
{
    X()
    {
        this.setName("T2");
        this.setPriority(4);
    }
    public void run()
    {
          synchronized(System.out){
          System.out.print("CLASS X:");
          System.out.println("Thread-Name:"+this.getName()+" , "+"Thread-Priority"+this.getPriority());
          }
    }
}
class Y extends Thread
{
    Y()
    {
        this.setName("T3");
        this.setPriority(Thread.MAX_PRIORITY);
    }
    public void run()
    {
          synchronized(System.out){
          System.out.print("CLASS Y:");
          System.out.println("Thread-Name:"+this.getName()+" , "+"Thread-Priority"+this.getPriority());
          }
    }
}
public class t3{
    public static void main(String[] args) {
        W o1=new W();
        X o2=new X();
        Y o3=new Y();
        o1.start();
        o2.start();
        o3.start();
    }
}