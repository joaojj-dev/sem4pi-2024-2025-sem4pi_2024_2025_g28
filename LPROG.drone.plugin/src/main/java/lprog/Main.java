package lprog;

import plugin.DroneLanguage0666Plugin;
import plugin.DroneLanguage086Plugin;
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

        DroneLanguage0666Plugin pluginDSL = new DroneLanguage0666Plugin();
        boolean isValid = pluginDSL.analyzeGrammar(selectedFilePath);


        if (isValid) {
            System.out.println("The file is valid.");
        } else {
            System.out.println("The file is invalid.");
        }
    }
}