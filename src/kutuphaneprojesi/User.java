/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kutuphaneprojesi;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sevvalaltun
 */
public abstract class User {
    
    private int ID;
    private String name;
    private int maxBooks;
    private List<Book> borrowedBooks;


 public User() {
        borrowedBooks = new ArrayList<>();
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMaxBooks() {
        return maxBooks;
    }

    public void setMaxBooks(int maxBooks) {
        this.maxBooks = maxBooks;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
}