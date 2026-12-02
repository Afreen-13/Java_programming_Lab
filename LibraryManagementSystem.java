
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Book
{
    int id;
    String title;
    String author;

    Book(int id, String title, String author)
    {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void display()
    {
        System.out.println("Book ID: " + id);
        System.out.println("Book Title: " + title);
        System.out.println("Book Author: " + author);
        System.out.println("--------------------");
    }
}

public class LibraryManagementSystem
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // ArrayList to store book records
        ArrayList<Book> books = new ArrayList<>();

        // HashMap to search books using Book ID
        HashMap<Integer, Book> bookMap = new HashMap<>();

        int choice;

        do
        {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                // Add Book
                case 1:
                {
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if(bookMap.containsKey(id))
                    {
                        System.out.println("Book ID already exists!");
                    }
                    else
                    {
                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Book Author: ");
                        String author = sc.nextLine();

                        Book b = new Book(id, title, author);

                        books.add(b);
                        bookMap.put(id, b);

                        System.out.println("Book added successfully!");
                    }

                    break;
                }

                // Delete Book
                case 2:
                {
                    System.out.print("Enter Book ID to delete: ");
                    int id = sc.nextInt();

                    Book b = bookMap.remove(id);

                    if(b != null)
                    {
                        books.remove(b);
                        System.out.println("Book deleted successfully!");
                    }
                    else
                    {
                        System.out.println("Book not found!");
                    }

                    break;
                }

                // Search Book
                case 3:
                {
                    System.out.print("Enter Book ID to search: ");
                    int id = sc.nextInt();

                    Book b = bookMap.get(id);

                    if(b != null)
                    {
                        System.out.println("Book Found!");
                        b.display();
                    }
                    else
                    {
                        System.out.println("Book not found!");
                    }

                    break;
                }

                // Update Book
                case 4:
                {
                    System.out.print("Enter Book ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Book b = bookMap.get(id);

                    if(b != null)
                    {
                        System.out.print("Enter New Book Title: ");
                        b.title = sc.nextLine();

                        System.out.print("Enter New Book Author: ");
                        b.author = sc.nextLine();

                        System.out.println("Book updated successfully!");
                    }
                    else
                    {
                        System.out.println("Book not found!");
                    }

                    break;
                }

                // Display All Books
                case 5:
                {
                    if(books.isEmpty())
                    {
                        System.out.println("No books available!");
                    }
                    else
                    {
                        System.out.println("\n===== BOOK RECORDS =====");

                        for(Book b : books)
                        {
                            b.display();
                        }
                    }

                    break;
                }

                // Exit
                case 6:
                {
                    System.out.println("Exiting Library Management System...");
                    break;
                }

                default:
                {
                    System.out.println("Invalid choice!");
                }
            }

        } while(choice != 6);

        sc.close();
    }
}
