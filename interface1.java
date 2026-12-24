interface GPS{
    void navigate();
}
interface  musicplayer{
    void playmusic();
}
class Car implements GPS,musicplayer{
    public void  navigate(){
        System.out.println("GPS Navigation started");
    }
    public void playmusic(){
        System.out.println("Music started");
    }
}
public class interface1 {
    public static void main(String[] args) {
        Car obj = new Car();
        obj.navigate();
        obj.playmusic();
    }
}
