package kutuphaneprojesi;
import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library(); 

        while (true) {

            System.out.println("\n--- Kütüphane Sistemi ---");
            System.out.println("1. Admin Girişi");
            System.out.println("2. Kullanıcı Girişi");
            System.out.println("3. Çıkış");
            

            int secim = input.nextInt();
            input.nextLine(); 

            switch (secim) {

                case 1 -> adminMenu(library, input);

                case 2 -> userLogin(library, input);

                case 3 -> {
                    System.out.println("Program kapatılıyor");
                    return;
                }

                default -> System.out.println("Geçersiz seçim!");
            }
        }
    }

    public static void adminMenu(Library library, Scanner input) {

       while (true) {
            System.out.println("\n--- Admin Menüsü ---");
            System.out.println("1. Kitap ekle");
            System.out.println("2. Kitap sil");
            System.out.println("3. Kullanıcı ekle");
            System.out.println("4. Geri dön");
            System.out.print("Seçiminiz: ");

       int secim = input.nextInt();
       input.nextLine();

         switch (secim) {
              case 1 -> {
                    System.out.print("Kitap adı: ");
                    String title = input.nextLine();
                    System.out.print("Yazar: ");
                    String author = input.nextLine();
                    System.out.print("Kategori: ");
                    String category = input.nextLine();

                    library.addBook(title, author, category);
                }
               case 2 -> {
                    System.out.print("Silinecek kitap ID: ");
                    int ID = input.nextInt();
                    input.nextLine();
                    library.removeBook(ID);
                }
               case 3 -> {
                    System.out.println("Kullanıcı Türü Seçin:");
                    System.out.println("1. Öğrenci");
                    System.out.println("2. Öğretmen");
                    System.out.print("Seçiminiz: ");

                    int userType = input.nextInt();
                    input.nextLine();

                    System.out.print("Kullanıcı adı: ");
                    String name = input.nextLine();

                    User u;
                    if (userType == 1) u = new Student();
                    else if (userType == 2) u = new Teacher();
                    else {
                        System.out.println("Hatalı seçim!");
                        break;
                    }

                    u.setName(name);
                    library.addUser(u);
                }
               case 4 -> {
                    return; 
        }
      }
        }
    }

    public static void userLogin(Library library, Scanner input) {

        System.out.print("Kullanıcı ID girin: ");
            int ID = input.nextInt();
            input.nextLine();

        User user = library.findUserById(ID);
        if (user == null) {
            System.out.println("Kullanıcı bulunamadı.");
            return;
        }

        System.out.println("Hoş geldiniz: " + user.getName());
         userMenu(library, user, input);
    }

    public static void userMenu(Library library, User user, Scanner input) {

      while (true) {
            System.out.println("\n--- Kullanıcı Menüsü ---");
            System.out.println("1. Kitapları Listele");
            System.out.println("2. Kitap Ödünç Al");
            System.out.println("3. Kitap İade Et");
            System.out.println("4. Çıkış");
            System.out.print("Seçim: ");

         int secim = input.nextInt();
         input.nextLine();

       switch (secim) {
                case 1 -> library.listBooks(); 
                case 2 -> {
                    System.out.print("Ödünç alınacak kitap ID: ");
                    int bookId = input.nextInt();
                    input.nextLine();
                    library.borrowBook(bookId, user);
                }
                case 3 -> {
                    System.out.print("İade edilecek kitap ID: ");
                    int bookId = input.nextInt();
                    input.nextLine();
                    library.returnBook(bookId, user);
                }
                case 4 -> {
                    System.out.println("Kullanıcı menüsünden çıkılıyor...");
                    return;
                }
                default -> System.out.println("Hatalı seçim!");
            }
         
        }
        
        
    }
}
