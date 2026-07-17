package app;

import ui.Menu;

public class Main {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println(" Welcome to the Student Management System ");
        System.out.println("==========================================");

        Menu menu = new Menu();
        menu.start();

        System.out.println("\nApplication closed successfully.");
    }
}