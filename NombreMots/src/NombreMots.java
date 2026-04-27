import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class NombreMots {
    public static void main(String[] args) {

        String fileName = "out/production/NombreMots/input.txt";
        int totalWords = 0;

        try {
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);


            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();


                String[] words = line.trim().split("\\s+");


                totalWords += words.length;
            }

            scanner.close();


            System.out.println("Nombre total de mots dans le fichier : " + totalWords  +  " mots");

        } catch (FileNotFoundException e) {
            System.out.println("Erreur : fichier introuvable !");
        }
    }
}
