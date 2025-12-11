/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kutuphaneprojesi;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String FILE_NAME = "library.txt";

   
    public static void saveData(List<Book> books, List<User> users) {
        try {
            PrintWriter pw = new PrintWriter(FILE_NAME);

            pw.println("BOOKS");
            for (Book b : books) {
                pw.println(b.getID() + "," + b.getTitle() + "," + b.getAuthor() + "," + b.getİsAvailable());
            }
            pw.println("USERS");
            for (User u : users) {
                pw.println(u.getID() + "," + u.getName());
            }

            pw.close();
            System.out.println("Veriler kaydedildi.");

        } catch (Exception e) {
            System.out.println(" Kaydetme hatası!");
        }
    }
    
public static LoadedData loadData(){
    
    List<Book> books = new ArrayList<>();
    List<User> users = new ArrayList<>();
        return null;
}


}
