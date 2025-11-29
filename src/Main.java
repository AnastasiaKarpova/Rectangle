import java.awt.*;

public class Main {
    public static void main(String[] args){
        Rectangle c = new Rectangle(5, 10);
        Rectangle d = new Rectangle();

        System.out.println("Площадь "+c.area());
        System.out.println("Периметр "+c.perimeter());

        System.out.println("Площадь "+d.area());
        System.out.println("Периметр "+d.perimeter());
    }
}
