
import java.io.*;
        import java.util.Scanner;

public class fileHandling {
    public static void main(String[] args) throws IOException {

        File a = new File("C:\\PLACEMENT PRACTISE\\untitled1\\lib\\car.txt"); // create new file
        FileWriter z = new FileWriter("C:\\PLACEMENT PRACTISE\\sumofevenindices\\findingVowels.txt");
        FileReader y = new FileReader("C:\\PLACEMENT PRACTISE\\sumofevenindices\\findingVowels.txt");
        File b = new File("C:\\PLACEMENT PRACTISE\\sumofevenindices\\findingVowels.txt"); // existing file

        try {
            if (a.createNewFile() && b.exists()) { // file handling
                System.out.println("creation of new file name " + a.getName());
                System.out.println("length of file is " + a.length());
                System.out.println("file can be able to write is " + a.canWrite());
                System.out.println("file can be able to read is " + a.canRead());
                System.out.println("the path of this file is " + a.getAbsolutePath());

                System.out.println(b.canRead() + b.getName());
                z.write("hello moni and the length of file is ");
                z.close();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (Scanner sc = new Scanner(y)) {
            while (sc.hasNextLine()) {
                String data = sc.nextLine();
                System.out.println(data); // file reader
            }

            try (FileInputStream h = new FileInputStream("C:\\PLACEMENT PRACTISE\\untitled1\\lib\\car.txt")) {
                int i;
                while ((i = h.read()) != -1) {
                    System.out.println("input stream readings are " + (char) i);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            try (
                    FileInputStream input = new FileInputStream("C:\\PLACEMENT PRACTISE\\untitled1\\lib\\car.txt");
                    FileOutputStream output = new FileOutputStream("C:\\PLACEMENT PRACTISE\\sumofevenindices\\findingVowels.txt", true)
            ) {
                int i;
                String text = "hello";
                while ((i = input.read()) != -1) {
                    output.write(i); // copy contents to another file
                }
                output.write(text.getBytes()); // write text to file
                System.out.println("successfully written the text");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            try (BufferedReader reader = new BufferedReader(new FileReader("C:\\PLACEMENT PRACTISE\\sumofevenindices\\findingVowels.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            try (BufferedWriter br = new BufferedWriter(new FileWriter("C:\\PLACEMENT PRACTISE\\sumofevenindices\\findingVowels.txt", true))) {
                br.newLine();
                br.write("1st line");
                br.newLine();
                br.write("2nd line");
                System.out.println("text is written in buffered writer");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
/*output:
creation of new file name car.txt
length of file is 0
file can be able to write is true
file can be able to read is true
the path of this file is C:\PLACEMENT PRACTISE\untitled1\lib\car.txt
truefindingVowels.txt
hello moni and the length of file is
successfully written the text
hello moni and the length of file is hello
text is written in buffered writer

Process finished with exit code 0
 */
