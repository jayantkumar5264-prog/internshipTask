import java.io.*;

public class FileOperationsDemo {

    public static void main(String[] args) {

        String fileName = "sample.txt";

        // 1. WRITE TO FILE
        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write("Hello, this is a sample file.\n");
            writer.write("This file is created using Java File Handling.\n");
            writer.close();
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error while writing file.");
        }

        // 2. READ FROM FILE
        try {
            FileReader reader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(reader);

            System.out.println("\nReading file content:");
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

            bufferedReader.close();
        } catch (IOException e) {
            System.out.println("Error while reading file.");
        }

        // 3. MODIFY FILE (APPEND DATA)
        try {
            FileWriter writer = new FileWriter(fileName, true);
            writer.write("\nThis line is added later to modify the file.");
            writer.close();
            System.out.println("\nFile modified successfully.");
        } catch (IOException e) {
            System.out.println("Error while modifying file.");
        }
    }
}
