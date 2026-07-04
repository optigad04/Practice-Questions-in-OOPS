class Person{
    String name;
    int id;
    
    Person(String name, int id){
        this.name=name;
        this.id = id;

    }
    void register(){
        System.out.println("Person" + name + "with id" + id + "is registerd.");
    }
}

class Student extends Person{
    int grade;

    Student(String name, int id, int grade){
        super(name, id);
        this.grade = grade;
    }
    @Override
    void register(){
        System.out.println("Student" + name + "with id" + id + "is registerd in grade" + grade );
    }
}

class Teacher extends Person{
    int salary;
    String subject;

    Teacher(String name, int id, int salary, String subject){
        super(name, id);
        this.salary = salary;
        this.subject = subject;
    }
    @Override
    void register(){
        System.out.println("Teacher" + name + "with id" + id + "is working with a salary of" + salary + "to teach" + subject);
    }
}

class Main{
    public static void main(String[] args){
        Person p1=new Student("Dante", 911, 11);
        Person p2=new Teacher("Mr. Logan", 992, 134000, "Mathematics");

        p1.register();
        p2.register();
    }
}