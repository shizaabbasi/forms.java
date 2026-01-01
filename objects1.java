abstract class objects{
    abstract void showShape();
    public void shape(){
        System.out.println("i'm from abstract class");
    }
}
class sphere extends objects{
    void showShape(){
        System.out.println("object type is sphere");
    }
}
public class objects1{
    public static void main(String[] args) {
        objects obj=new sphere();
        obj.showShape();
    }
}