package lprog;

import plugin.DroneLanguage0666Plugin;
import plugin.DroneLanguage086Plugin;
import plugin.DroneLanguage086Visitor;
import plugin.GrammarPlugin;

import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String folderPath = "LPROG.drone.plugin/src/main/resources";

        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No files found in the folder.");
            return;
        }

        int choiceLang = -1;
        while (choiceLang < 1 || choiceLang > 3) {
            System.out.println("\nSelect one of languages below:\n1-DSL version 1.0.0\n2-DroneTwo programming language version 0.666\n3-DroneOne programming language version 0.86");

            choiceLang = scanner.nextInt();

            if (choiceLang < 1 || choiceLang > 3) {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        int choice = -1;
        while (choice < 1 || choice > files.length) {
            System.out.println("\nSelect one of the files below:");
            for (int i = 0; i < files.length; i++) {
                System.out.println((i + 1) + ". " + files[i].getName());
            }

            System.out.print("Enter the file number: ");
            choice = scanner.nextInt();

            if (choice < 1 || choice > files.length) {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        String selectedFilePath = files[choice - 1].getAbsolutePath();
        System.out.println("Selected file: " + selectedFilePath);

        boolean isValid = switch (choiceLang) {
            case 1 -> {
                GrammarPlugin pluginDSL = new GrammarPlugin();
                yield pluginDSL.analyzeGrammar(selectedFilePath);
            }
            case 2 -> {
                DroneLanguage0666Plugin plugin666 = new DroneLanguage0666Plugin();
                yield plugin666.analyzeGrammar(selectedFilePath);
            }
            case 3 -> {
                DroneLanguage086Plugin plugin086 = new DroneLanguage086Plugin();
                yield plugin086.analyzeGrammar(selectedFilePath);
            }
            default -> false;
        };


        if (isValid) {
            System.out.println("The file is valid.");
        } else {
            System.out.println("The file is invalid.");
        }
    }
}