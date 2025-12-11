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
public class Library {
      private List<Book> books;    
      private List<User> users;
      private int nextBookId=1;
      private int nextUserId =1;
    
      public Library() {
         books= new ArrayList<>();
         users= new ArrayList<>();
         
      }
      public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("Kütüphanede kitap yok.");
            return;
        }

        System.out.println("\n--- Kütüphanedeki Kitaplar ---");
        for (Book b : books) {
            System.out.println("ID: " + b.getID() +
                               ", Başlık: " + b.getTitle() +
                               ", Yazar: " + b.getAuthor() +
                               ", Kategori: " + b.getCategory() +
                               ", Durum: " + (b.getİsAvailable() ? "Mevcut" : "Ödünçte"));
        }
    }
      public void addBook(String title,String author,String category){
          Book b = new Book();
          
          b.setID(nextBookId);
          nextBookId++;
          
          b.setTitle(title);
          b.setAuthor(author);
          b.setCategory(category);
          b.setİsAvailable(true);
          
          books.add(b);
          
          System.out.println("Kitap eklendi: " + b.getTitle());
    }
      
               
     public void removeBook(int ID){
         
         Book target =null;
             
         for(Book b: books){
             if(b.getID()== ID ){
                 target = b;
                 break;
             }
         }
          
         if(target ==null){
             System.out.println("Kitap bulunamadı");
             return;
         }
         
         if (!target.getİsAvailable()){
             System.out.println("Kitap ödünçte silinemez");
             return;
         }
          books.remove(target);
        System.out.println("Kitap silindi: " + target.getTitle());
    } 
         public void addUser(User u){
         u.setID(nextUserId);
         nextUserId++;
           users.add(u);
             System.out.println("kullanıcı eklendi: "+ u.getName());
                 
      }
         
       public void borrowBook(int bookID, User user){
           
         for (Book b: books){
             
             if(b.getID()==bookID){
                 
              if(!b.getİsAvailable()){
                  System.out.println("Bu kitap zaten ödünçte");
                  return;
              }   
              
              if(user.getBorrowedBooks().size()>= user.getMaxBooks()){
                  System.out.println("Kullanıcı daha fazla kitap alamaz");
                  return;
              }
              
              b.setİsAvailable(false);
              user.getBorrowedBooks().add(b);
                 
              
                 System.out.println(user.getName()+ "Kitabı ödünç aldı: " + b.getTitle());
                 return;
             }
         }   
           
             System.out.println("Kitap bulunamadı!");
       }
       
       public void returnBook(int bookID, User user){
           
            for (Book b: books){
             
             if(b.getID()==bookID){
              if (b.getİsAvailable()) {  
                System.out.println("Kitap zaten kütüphanede.");
                return;
            }   
                 
             }
            b.setİsAvailable(true);               
            user.getBorrowedBooks().remove(b);  
            System.out.println(user.getName() + " kitabı iade etti: " + b.getTitle());
            return;
        }
       }
       public List<Book> searchByTitle(String keyword) {
        List<Book> result = new ArrayList<>();

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    public List<Book> searchByAuthor(String author) {
        List<Book> result = new ArrayList<>();

        for (Book b : books) {
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    public List<Book> searchByCategory(String category) {
        List<Book> result = new ArrayList<>();

        for (Book b : books) {
            if (b.getCategory().equalsIgnoreCase(category)) {
                result.add(b);
            }
        }
        return result;
    }

    public User findUserById(int id) {
        for (User u : users) {
            if (u.getID() == id) {
                return u;
            }
        }
        return null;
    }

    public Book findBookById(int id) {
        for (Book b : books) {
            if (b.getID() == id) {
                return b;
            }
        }
        return null;
    
    }
       
       
}


 