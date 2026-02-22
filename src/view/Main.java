package view;

import controller.Controller;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Controller controller = new Controller();

        System.out.print("Insira um valor de 0 à 12: ");
        int value = sc.nextInt();
        System.out.println();
        while (value < 0 || value > 12) {
            System.out.print("O valor não atende aos requisitos. Insira outro: ");
            value = sc.nextInt();
            System.out.println();
        }

        System.out.println(controller.factorial(value));
    }
/*
    public static int[] vectorCreator() {
        int[] vector = new int[(int) (Math.random() * 10 + 10)];
        int length = vector.length;

        for (int i = 0; i <length; i++) {
            vector[i] = (int) (Math.random() * 100) - 50;
        }
        return vector;
    }

    public static void showVector(int[] vector) {
        System.out.println("Showing vector:");
        for (int e : vector) {
            System.out.println(e);
        }
        System.out.println("====================");
    }
*/
}