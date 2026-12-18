public class student {
    String name;
    int age;
    student(){
        name = "gopinath";
        age = 20;
    }
    
    void display(){
        System.out.println("student name:"+name);
        System.out.println("student age:"+age);

    }


    public static void main(String[] agrs){
        student s1  = new student();
        s1.display();
    }
}

    

