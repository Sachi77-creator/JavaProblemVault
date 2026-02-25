public class MultipleInheritance {
    public static void main(String[] args) {
        Person p = new Person();
        p.manage();
        p.study();
    }
}
interface Admin {
    void manage();
}

interface Student {
    void study();
}

class Person implements Admin, Student {
    public void manage() {
        System.out.println("Managing administrative tasks...");
    }
    
    public void study() {
        System.out.println("Studying for exams...");
    }
}


