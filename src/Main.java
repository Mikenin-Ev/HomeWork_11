import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void definitionLeapYear() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ведите год для проверки: ");
        int year = sc.nextInt();
        int originalYear = 1584;
        if (year >= originalYear && (year % 400 ==0 || (year % 4 == 0 && year % 100 != 0))){
            System.out.println(year + " год является високосным");
        } else System.out.println(year + " год не является високостным");
    }
    public static void choosUpdate() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Выберите 0 - если Android или 1 - если iOS...");
        int clientOS = sc.nextInt();
        System.out.println("Введите год выпуска вашего телефона: ");
        int clientDeviceYear = sc.nextInt();
        int currentYear = LocalDate.now().getYear();
        if (clientDeviceYear == currentYear){
            switch (clientOS) {
                case 0:
                    System.out.println("Установите версию приложения для Android по ссылке");
                    break;
                case 1:
                    System.out.println("Установите версию приложения для iOS по ссылке");
                    break;
                default:
                    System.out.println("Выберите 0 или 1...");
            }
        } else if (clientDeviceYear < currentYear) {
            switch (clientOS) {
                case 0:
                    System.out.println("Установите облегчённую версию приложения для Android по ссылке");
                    break;
                case 1:
                    System.out.println("Установите облегчённую версию приложения для iOS по ссылке");
                    break;
                default:
                    System.out.println("Выберите 0 или 1...");
            }
        } else System.out.println("Будующее прийдёт, но потом:)");
        System.out.println(" ");
    }
    public static void calculationOfDelivery() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите расстояние доставки: ");
        int deliveryDistance = sc.nextInt();
        int days = 2;
        if (deliveryDistance > 100){
            System.out.println("Свыше 100 км. доставки нет...");
        } else if (deliveryDistance <= 20 && deliveryDistance >= 0){
            System.out.println("Доставка в пределах " + deliveryDistance + " км, занимает сутки");
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            System.out.println("Доставка в пределах от 20 км. до 60 км. займёт " + days + " день");
        } else if (deliveryDistance > 60 && deliveryDistance <= 100){
            days = days + 1;
            System.out.println("Доставка в пределах от 60 км. до 100 км. займёт " + days + " дней");
        } else if (deliveryDistance < 0) {
            System.out.println("В рамках физики Ньютона и Эйнштейна расстояние не может быть отрицательным:)");
        }
        System.out.println(" ");

    }
    public static void main(String[] args) {
        System.out.println("Задача № 1.");
        definitionLeapYear();
        System.out.println(" ");
        System.out.println("Задача № 2.");
        choosUpdate();
        System.out.println("Задача № 3.");
        calculationOfDelivery();
    }
}
