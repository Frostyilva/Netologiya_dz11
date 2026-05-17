
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PasswordChecker checker = new PasswordChecker();
        System.out.println("Enter minimal length of password: ");
        String minStr = scanner.nextLine();
        int min = Integer.parseInt(minStr);
        checker.setMinLength(min);
        System.out.println("Enter maximum repeats symbols in password: ");
        String maxRepStr = scanner.nextLine();
        int maxRep = Integer.parseInt(maxRepStr);
        checker.setMaxRepeats(maxRep);

        while (true) {
            System.out.println("Ведите пароль или end: ");
            String password = scanner.nextLine();

            if ("end".equals(password)){
                break;
            }
            checker.verify(password);

            try {
                if (checker.verify(password)) {
                    System.out.println("Подходит!");
                    break;
                } else {
                    System.out.println("Не подходит!");
                }
            } catch (IllegalStateException e) {
                System.out.println("Ошибка");
            }
        }
    }
}