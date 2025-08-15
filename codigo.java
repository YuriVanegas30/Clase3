import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        int hora = LocalTime.now().getHour();
        String saludo = (hora < 12) ? "Buenos días" : (hora < 19) ? "Buenas tardes" : "Buenas noches";
        System.out.println(saludo + ", Yuri!");
    }
}