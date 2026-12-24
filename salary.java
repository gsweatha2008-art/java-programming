interface student{
    void studyof();
}
interface employee{
    void workingof();
}
class person implements student,employee{
    public void studyof(){
        System.out.println("The  person is studying");
    }
    public void workingof(){
        System.out.println("The person is Working ");
    }
}
public class salary {
    public static void main(String[]args){
        person p = new person();
        p.studyof();
        p.workingof();
    }
}
