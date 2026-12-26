//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

void main() {
    // Test Scanner object with and without clearing the input buffer
     Scanner scanner = new Scanner(System.in);
    // Ask for name (String);
    // System.out.println("What is your name?");
    // String name = scanner.nextLine();
    // System.out.println("Hello " + name);

    // Ask for age
    // System.out.println("How old are you?");
    // int age = scanner.nextInt();
    // System.out.printf("Your name is %s, and you are %d years old", name, age);

    // Buffer is not cleared. Try to obtain more information from the user
    // System.out.println("What is your favourite color?");
    // clear buffer
    // scanner.nextLine();
    // if input buffer is not cleared, colour is never saved in a variable and the programme breaks
    // String colour = scanner.nextLine();
    // System.out.println(name + " I didn't know that your favourite color is: " + colour);

    // 2. Working with File(s)
    File myFile = new File("demoFile.txt");

    try {
        myFile.createNewFile();

        if (myFile.exists()) {
            System.out.println("File exists - do you want me to delete it? Only yes/no answers are accepted.");
        }

        String userRequest = scanner.nextLine();

        if (userRequest.equals("yes")) {
            myFile.delete();
        }

        System.out.println("Do you want to write something to the file? Say 'yes' if you do.");
        String wantsToWrite = scanner.nextLine();

        if (wantsToWrite.equals("yes")) {
            System.out.println("Cool! Let me know what you want to write the file.");
        }

        String textToWrite = scanner.nextLine();

        try {
            // can also use try-with-resources approach to have the writer close itself automatically
            FileWriter writer = new FileWriter("Demofile.txt");
            // We can also use BufferedWriter
            // BufferedWriter writer = new BufferedWriter(fileWriter); //if testing this, rename writer to fileWriter
            writer.write(textToWrite);
            System.out.println("Your message was successfully written to the file.");
            writer.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }

        System.out.println("Do you want me to read the file back to you? Say 'yes' if you do.");

        String shouldRead = scanner.nextLine();

        if (shouldRead.equals("yes")) {
            // Scanner Reader = new Scanner(myFile);
            // System.out.println(Reader.nextLine());
            // we can also use FileReader to read the file
            FileReader reader = new FileReader(myFile);
            // System.out.println(reader.readAllAsString());
            // or we can use BufferedReader
            BufferedReader bufferedReader = new BufferedReader(reader);
            System.out.println(bufferedReader.readLine());
            reader.close();
        }
        // for testing purposes redirect System.out stream to a PrintStream, then open and write into a new file
        PrintStream out = new PrintStream("output.txt");
        System.setOut(out);
        System.out.println("This final console message will be saved into a txt file (for demo/test purposes)");
        // make sure all data is flushed and written to output.txt
        System.out.close();
        // close stream
        out.close();

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}