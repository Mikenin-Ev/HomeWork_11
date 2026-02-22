import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void definitionLeapYear() { //объявляем метод "поис високосного года"
        Scanner sc = new Scanner(System.in); //ручной ввод, интересующего нас года
        System.out.println("Ведите год для проверки: ");
        int year = sc.nextInt();
        int originalYear = 1584;
        if (year >= originalYear && (year % 400 ==0 || (year % 4 == 0 && year % 100 != 0))){ // ввод ограничний, хотя не пойму, зачем ограничивать 100, т.к. 100 делится на 4 без остатка
            System.out.println(year + " год является високосным"); //Вывод сообщения
        } else System.out.println(year + " год не является високостным");
    }
    public static void choosUpdate() { //метод "выбора апдейта"
        Scanner sc = new Scanner(System.in);
        System.out.println("Выберите 0 - если Android или 1 - если iOS...");
        int clientOS = sc.nextInt();//выбор операционки, ручным вводом
        System.out.println("Введите год выпуска вашего телефона: ");
        int clientDeviceYear = sc.nextInt();//ручной ввод года выпуска телефона
        int currentYear = LocalDate.now().getYear();
        if (clientDeviceYear == currentYear){//сравнение года выпуска телефона с нужным рам, нынешним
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
    public static void calculationOfDelivery() { // метод "опраделения времени доставки"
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
            days += 1;
            System.out.println("Доставка в пределах от 60 км. до 100 км. займёт " + days + " дней");
        } else if (deliveryDistance < 0) {
            System.out.println("В рамках физики Ньютона и Эйнштейна расстояние не может быть отрицательным:)");
        }
        System.out.println(" ");
    }
    public static void main(String[] args) {
        System.out.println("Задача № 1.");
        definitionLeapYear(); // Вывод в консоль високосного/невисокосного года припомощи метода
        System.out.println(" ");
        System.out.println("Задача № 2.");
        choosUpdate(); // Вывод в консоль сообщения об обнавлении
        System.out.println("Задача № 3.");
        calculationOfDelivery(); // Вывод в консоль результата работы метода
    }
}
