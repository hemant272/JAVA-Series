import java.util.*;

class Book 
{
    String bookId, title, author;
    int quantity;

    Book(String bookId, String title, String author, int quantity) 
    {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }
}

class Member 
{
    String memberId, name, email, contact;

    Member(String memberId, String name, String email, String contact) 
    {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.contact = contact;
    }
}

class LibrarySystem 
{
    Book[] books = new Book[100];
    Member[] members = new Member[100];
    int bookCount = 0;
    int memberCount = 0;
    Scanner sc = new Scanner(System.in);

    void addBook() 
    {
        System.out.print("Enter Book ID: ");
        String bookId = sc.next();
        sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        books[bookCount++] = new Book(bookId, title, author, quantity);
        System.out.println("Book added successfully!");
    }

    void viewBooks() 
    {
        if (bookCount == 0) 
        {
            System.out.println("No books available.");
            
        }

        System.out.println("\nList of Books:");
        for (int i = 0; i < bookCount; i++) 
        {
            Book b = books[i];
            System.out.println((i+1) + ". ID: " + b.bookId + ", Title: " + b.title + ", Author: " + b.author + ", Quantity: " + b.quantity);
        }
    }

    void searchBook() 
    {
        System.out.print("Enter title to search: ");
        String searchTitle = sc.nextLine().toLowerCase();
        boolean found = false;

        for (int i = 0; i < bookCount; i++) 
        {
            if (books[i].title.toLowerCase().contains(searchTitle)) 
            {
                Book b = books[i];
                System.out.println("Found: ID: " + b.bookId + ", Title: " + b.title + ", Author: " + b.author + ", Quantity: " + b.quantity);
                found = true;
            }
        }

        if (!found) 
        {
            System.out.println("Book not found.");
        }
    }

    void addMember() 
    {
        System.out.print("Enter Member ID: ");
        String memberId = sc.next();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        members[memberCount++] = new Member(memberId, name, email, contact);
        System.out.println("Member added successfully!");
    }

    void viewMembers() 
    {
        if (memberCount == 0) 
        {
            System.out.println("No members found.");
        }

        System.out.println("\nList of Members:");
        for (int i = 0; i < memberCount; i++) 
        {
            Member m = members[i];
            System.out.println((i+1) + ". ID: " + m.memberId + ", Name: " + m.name + ", Email: " + m.email + ", Contact: " + m.contact);
        }
    }
}

public class Library_Management 
{
    public static void main(String[] args) 
    {
        LibrarySystem ls = new LibrarySystem();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Add Member");
            System.out.println("5. View Members");
            System.out.println("6. Exit");
            System.out.print("\nEnter choice: \n");
            choice = sc.nextInt();

            switch(choice) 
            {
                case 1: ls.addBook(); break;
                case 2: ls.viewBooks(); break;
                case 3: ls.searchBook(); break;
                case 4: ls.addMember(); break;
                case 5: ls.viewMembers(); break;
                case 6: System.out.println("Exit..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while(choice != 6);
    }
}
