package us.mattgreen;

import java.util.ArrayList;
import java.util.Scanner;

public class ObjectCreator {

    private ArrayList<Talkable> zoo;
    private Scanner scanner;

    public ObjectCreator(ArrayList<Talkable> zoo) {
        this.zoo = zoo;
        this.scanner = new Scanner(System.in);
    }

    public void addAnimal() {
        System.out.print("What type of animal/person would you like to create? (dog, cat, teacher): ");
        String type = scanner.nextLine().trim().toLowerCase();

        switch (type) {
            case "dog":
                addDog();
                break;
            case "cat":
                addCat();
                break;
            case "teacher":
                addTeacher();
                break;
            default:
                System.out.println("Invalid type entered.");
        }
    }

    private void addDog() {
        System.out.print("Enter the dog's name: ");
        String name = scanner.nextLine();

        boolean friendly = readBoolean("Is the dog friendly? (true/false): ");

        zoo.add(new Dog(friendly, name));
        System.out.println("Dog added.");
    }

    private void addCat() {
        System.out.print("Enter the cat's name: ");
        String name = scanner.nextLine();

        int mousesKilled = readInt("Enter number of mice killed: ");

        zoo.add(new Cat(mousesKilled, name));
        System.out.println("Cat added.");
    }

    private void addTeacher() {
        System.out.print("Enter the teacher's name: ");
        String name = scanner.nextLine();

        int age = readInt("Enter the teacher's age: ");

        zoo.add(new Teacher(age, name));
        System.out.println("Teacher added.");
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a whole number.");
            }
        }
    }


    private boolean readBoolean(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim().toLowerCase();

                if (input.equals("true")) {
                    return true;
                } else if (input.equals("false")) {
                    return false;
                } else {
                    throw new IllegalArgumentException();
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid entry. Please type true or false.");
            }
        }
    }
}