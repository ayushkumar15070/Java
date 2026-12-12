import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class FileReader {
 public static void main(String[] args) {
 String fileName = "student.txt";
 // Writing data to the file
 try {
 FileWriter fw = new FileWriter(fileName);
 fw.write("Roll No : 101\n");
 fw.write("Name : Rahul\n");
 fw.write("Branch : Computer Science\n");
 fw.close();
 System.out.println("Data written successfully.");
 } catch (IOException e) {
 System.out.println("Error while writing to file.");
 }
 // Reading data from the file
 try {
 FileReader fr = new FileReader(fileName);
 int ch;
 System.out.println("\nContents of the file:");
 while ((ch = fr.read()) != -1) {
 System.out.print((char) ch);
 }
 fr.close();
 } catch (IOException e) {
 System.out.println("Error while reading the file.");
 }
 }
}