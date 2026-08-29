import controller.*;
import view.*;
public class Main {
    public static void main(String[] args) {
        View v = new View();
        RequestController r = new RequestController(v);
        r.menuControl();
    }
}
