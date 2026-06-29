//TIP Для <b>запуска</b> кода нажмите <shortcut actionId="Run"/> или
// щелкните значок <icon src="AllIcons.Actions.Execute"/> в боковой области.
import java.util.Scanner;

public class Main {
    public static boolean isLeapYear(int year){
        if(year % 400 == 0){
           return true;
        }else{
            if(year % 4 == 0 && year % 100 !=0)
                return true;
            else
                return false;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int year = 0, days = 0, score = 0;
        while(true){
            System.out.print("Введите год в формате YYYY: ");
            year = scanner.nextInt();

            System.out.println("Введиде число дней: ");
            days = scanner.nextInt();

            // Проверка на год
            if(isLeapYear(year) && days != 366){
                System.out.println("Неправильно в году " + 366 +  " дней! ");
                System.out.println("Наброно очков: " + score);
                break;
            }
            if(!isLeapYear(year) && days != 365){
                System.out.println("Неправильно в году " + 365 +  " дней! ");
                System.out.println("Наброно очков: " + score);
                break;
            }
            score++;
        }



    }
}