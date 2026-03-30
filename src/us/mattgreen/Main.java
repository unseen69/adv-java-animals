package us.mattgreen;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private final static FileOutput outFile = new FileOutput("animals.txt");

    public static void main(String[] args) {
        ArrayList<Talkable> zoo = new ArrayList<>();
        ObjectCreator creator = new ObjectCreator(zoo);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            creator.addAnimal();

            System.out.print("Would you like to add another? (y/n): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("n") || answer.equals("no")) {
                break;
            }
        }

        for (Talkable thing : zoo) {
            printOut(thing);
        }

        outFile.fileClose();

        FileInput indata = new FileInput("animals.txt");
        String line;
        while ((line = indata.fileReadLine()) != null) {
            System.out.println(line);
        }
        indata.fileClose();
    }

    public static void printOut(Talkable p) {
        System.out.println(p.getName() + " says=" + p.talk());
        outFile.fileWrite(p.getName() + " | " + p.talk());
    }
}
