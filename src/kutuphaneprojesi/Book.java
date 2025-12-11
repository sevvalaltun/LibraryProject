/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kutuphaneprojesi;

/**
 *
 * @author sevvalaltun
 */
public class Book {
    
    private int ID;
    private String title;
    private String author;
    private String category;
    private boolean isAvailable;
            
    
    public Book(){
        
    }
    public Book (int ID, String title, String author,String category, boolean isAvailable){
        this.ID= ID;
        this.title= title;
        this.author=author;
        this.category= category;
        this.isAvailable = isAvailable;
      
        
    }
    
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author){
        this.author = author;
        
    }
    
    public String getCategory(){
        return category;
    }
    
    public void setCategory(String category){
        this.category = category;
        
    }
    public boolean getİsAvailable(){
        return isAvailable;
            
    
    }
    public void setİsAvailable(boolean isAvailable){        
        this.isAvailable=isAvailable;
        
    }

}

