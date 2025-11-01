import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите имя вашего пса");
        String name = in.nextLine();
        try {
            Dog.checkName(name);
            System.out.println("Все хорошо");
        } catch (nameException e){
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}