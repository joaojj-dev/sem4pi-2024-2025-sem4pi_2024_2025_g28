package lprog;
import plugin.ShowFileCreator;
import plugin.ShowPlugin;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        ShowPlugin plugin = new ShowPlugin();

        while (true) {
            int choice;

            while (true) {
                System.out.println("\nChoose an option:");
                System.out.println("1 - Test without errors");
                System.out.println("2 - Test with errors");
                System.out.println("3 - Exit");
                System.out.print("Enter your choice: ");

                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine(); // Clear the buffer
                    if (choice >= 1 && choice <= 3) {
                        break; // Valid choice
                    }
                } else {
                    scanner.nextLine(); // Clear invalid input
                }
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
            }

            switch (choice) {
                case 1 -> {
                    String showFile = generateMockUpDataNoErrors();
                    if (plugin.analyzeFigureDSL(showFile)) {
                        System.out.println("Parsing completed successfully without errors.");
                    } else {
                        System.out.println("Parsing completed with errors.");
                    }
                }
                case 2 -> {
                    String showFile = generateMockUpDataWithErrors();
                    if (plugin.analyzeFigureDSL(showFile)) {
                        System.out.println("Parsing completed successfully without errors.");
                    } else {
                        System.out.println("Parsing completed with errors.");
                    }
                }
                case 3 -> {
                    System.out.println("Exiting the program...");
                    return;
                }
            }
        }
    }

    public static String generateMockUpDataNoErrors() {
        String showId = "show1";
        Map<String, String> allFiguresMap = new HashMap<>();

        for (int i = 1; i <= 3; i++) {
            String key = "CKM" + i;

            allFiguresMap.put(key, figureFileNoErrors());
        }
        ShowFileCreator showFileCreator = new ShowFileCreator(showId, allFiguresMap);

        return showFileCreator.createShowFile();
    }

    public static String generateMockUpDataWithErrors() {
        String showId = "show1";
        Map<String, String> allFiguresMap = new HashMap<>();

        for (int i = 1; i <= 3; i++) {
            String key = "CKM" + i;

            allFiguresMap.put(key, figureFileWithErrors());
        }
        ShowFileCreator showFileCreator = new ShowFileCreator(showId, allFiguresMap);

        return showFileCreator.createShowFile();
    }

    private static String figureFileNoErrors() {
        String figure = """
                DSL version 1.1.23;

                DroneType droneTypeA;

                Position aPos = (0,0,0);
                Position anotherPos = (0, 10, 0);
                Position zAxis = (0,0,1);

                Velocity aVelocity = 5.1;
                Velocity rotVelocity = PI/10;

                Distance aLenght = 20;

                Line aLine(aPos, aLenght, droneTypeA);
                Rectangle aRectangle(anotherPos, aLenght, aLenght, droneTypeA);

                before
                	aLine.lightsOn(YELLOW);
                	aLine.move((0, 0, 1),30, aVelocity);
                	aRectangle.lightsOn(GREEN);
                	aRectangle.move((0, 0, 1),40, aVelocity);
                endbefore

                group
                	aLine.rotate(aPos, zAxis, 2*PI, rotVelocity);
                	aRectangle.rotate(aPos, zAxis, -2*PI, rotVelocity);
                endgroup

                pause(10);

                aLine.lightsOn(RED);
                aRectangle.lightsOn(RED);

                after
                	aLine.move((0, 0, -1),30, aVelocity);
                	aRectangle.move((0, 0, -1),40, aVelocity);
                	aLine.lightsOff;
                	aRectangle.lightsOff;
                endafter
                """;

        return figure;
    }

    private static String figureFileWithErrors() {
        String figure = """
                DSL version 1.1.23;

                DroneType droneTypeA;

                Position aPos = (0,0,0);
                Position anotherPos = (0, 10, 0);
                Position zAxis = (0,0,1);

                Velocity aVelocity = 5.1;
                Velocity rotVelocity = PI/10;

                Distance aLenght = 20;

                Line aLine(aPos, aLenght, droneTypeA);
                Rectangle aRectangle(anotherPos, aLenght, aLenght, droneTypeA);

                before
                	aLine.lightsOn(YELLOW);
                	aLine.move((0, 0, 1),30, aVelocity);
                	aRectangle.lightsOn(GREEN);
                	aRectangle.move((0, 0, 1),40, aVelocity);
                endbefore""";

        return figure;
    }
}