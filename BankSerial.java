import java.io.*;
class Bank implements Serializable{
    String name;
    String bname;
    int acno;
    transient double balance;
    Bank(String name,String bname,int acno,double balance)
    {
        this.name=name;
        this.bname=bname;
        this.acno=acno;
        this.balance=balance;
    }
    Bank(){}
    void display(){
        System.out.println("The name of the customer:"+name);
        System.out.println("The branch name :"+bname);
        System.out.println("The account number of the customer:"+acno);
        System.out.println("The balance of the customer:"+balance);
    }
}
public class BankSerial{
    public static void main(String []args){
        Bank b=new Bank("Sachin","Attur",45045,2344.287);
        b.display();
        try(ObjectOutputStream obj=new ObjectOutputStream(new FileOutputStream("BankDetails.ser"));ObjectInputStream in=new ObjectInputStream
        (new FileInputStream("BankDetails.ser")))
        {
            obj.writeObject(b);
            System.out.println("Serialized successfully!~!");
            Bank cout=(Bank)in.readObject();
            System.out.println("Deserialized sucessfully!~!");
            System.out.println("Name:"+cout.name);
            System.out.println("Branch:"+cout.bname);
            System.out.println("Accountno:"+cout.acno);
            System.out.println("Balance:"+cout.balance);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

}
