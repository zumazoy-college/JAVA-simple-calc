package org.example;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод данных
        System.out.print("Введите первое число: ");
        int a = scanner.nextInt();
        System.out.print("Введите второе число: ");
        int b = scanner.nextInt();

        // Сложение
        int c = a + b;
        System.out.println("Результат сложения: " + c);

        // Вычитание
        int d = a - b;
        System.out.println("Результат вычитания: " + d);

        // Умножение
        int e = a * b;
        System.out.println("Результат умножения: " + e);

        // Деление
        if(b == 0){
            System.out.println("Результат деления: делить на ноль нельзя!");
        }
        else{
            int f = a / b;
            System.out.println("Результат деления: " + f);
        }

        // Деление с остатком
        if(b == 0){
            System.out.println("Результат деления с остатком: делить на ноль нельзя!");
        }
        else{
            int g = a % b;
            System.out.println("Результат деления с остатком: " + g);
        }

        // Возведение в степень
        System.out.println("Результат возведения первого числа в степень второго: " + Math.pow(a, b));

        // Среднее арифметическое
        double j = (double)c / 2;
        System.out.println("Результат среднего арифметического значения " + j);

        scanner.close();
    }
}