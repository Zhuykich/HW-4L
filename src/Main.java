//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        byte clientOS = 1;
        if (clientOS == 0){
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        short clientDeviceYear = 2014;
        if (clientOS == 0 && clientDeviceYear < 2015){
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        int year = 2400;
        if (year > 1584 && year % 4 == 0 && year % 100 != 0){
            System.out.println(year + " год является високосным");
        } else if (year > 1584 && year % 400 == 0){
            System.out.println(year + " год является високосным");
        } else System.out.println(year + " год не является високосным");

        int deliveryDistance = 95;
        if (deliveryDistance <= 20){
            System.out.println("Потребуется дней: 1");
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            System.out.println("Потребуется дней: 2");
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            System.out.println("Потребуется дней: 3");
        } else System.out.println("Доставки нет");

        byte monthNumber = 12;
        switch (monthNumber){
            case 1:
                System.out.println("Месяц - январь, зима");
                break;
            case 2:
                System.out.println("Месяц - февраль, зима");
                break;
            case 3:
                System.out.println("Месяц - март, весна");
                break;
            case 4:
                System.out.println("Месяц - апрель, весна");
                break;
            case 5:
                System.out.println("Месяц - май, весна");
                break;
            case 6:
                System.out.println("Месяц - июнь, лето");
                break;
            case 7:
                System.out.println("Месяц - июль, лето");
                break;
            case 8:
                System.out.println("Месяц - август, лето");
                break;
            case 9:
                System.out.println("Месяц - сентябрь, осень");
                break;
            case 10:
                System.out.println("Месяц - октябрь, осень");
                break;
            case 11:
                System.out.println("Месяц - ноябрь, осень");
                break;
            case 12:
                System.out.println("Месяц - декабрь, зима");
                break;
            default:
                System.out.println("Месяц неизвестен, сезон неизвестен");
        }
    }
}