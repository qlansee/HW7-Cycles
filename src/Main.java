import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int toadEyesCount = 0;          //Жабьи глаза
        int ghoulTearsCount = 0;        //Слезы вурдалака
        int ravenBonesCount = 0;        //Кости ворона
        int dumplingsCount = 0;         //Пельмени(а почему, собственно нет? xD )

        boolean isCanCraft = false;

        Scanner sc = new Scanner(System.in);

        System.out.println("Введите кол-во Жабьих глаз:");
        int toadEyes = sc.nextInt();
        System.out.println("Введите кол-во Слёз вурдалака:");
        int ghoulTears = sc.nextInt();
        System.out.println("Введите кол-во Костей ворона:");
        int ravenBones = sc.nextInt();
        System.out.println("Введите кол-во Пельменей:");
        int dumplings = sc.nextInt();



        //Рецепты Эликсиров:
        // 1. 3 Жабьих глаза + 1 кость ворона - Эликсир зоркости
        // 2. 2 кости ворона + 4 пельменя - Эликсир стойкости
        // 3. 7 слез вурдалака + 1 пельмень + 2 жабьих глаза - Эликсир скрытности
        // 4. 5 слез вурдалака + 10 пельменей + 4 жабьих глаза + 3 кости ворона - Запретный эликсир

        //todo дописать логику программы сюда

        String not = "Ингридиентов недостаточно ни на один из Эликсиров";

        int a = toadEyes;
        int b = ghoulTears;
        int c = ravenBones;
        int d = dumplings;


        if (a >= 3 && c >= 1) {
            System.out.println("Вы можете изготовить Эликсир зоркости");
            isCanCraft = true;
        }
        if (c >= 2 && d >= 4) {
            System.out.println("Вы можете изготовить Эликсир стойкости");
            isCanCraft = true;
        }
        if (b >= 7 && d >= 1 && a >= 2) {
            System.out.println("Вы можете изготовить Эликсир скрытности");
            isCanCraft = true;
        }
        if (b >= 5 && d >= 10 && a >= 4 && c >= 3) {
            System.out.println("Вы можете изготовить Запретный эликсир");
            isCanCraft = true;
        }
        if (isCanCraft == false) {
            System.out.println(not);
        }
    }
}