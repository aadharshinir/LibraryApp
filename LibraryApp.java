import java.util.ArrayList;
import java.util.Scanner;

class InvalidAmountException extends Exception{
    public InvalidAmountException(String message)
    {
        super(message);
    }
}

class Book{
    protected String title;
    protected String author;
    protected double price;
    protected String isbn;

    public Book()
    {
    }

    public Book(String title,String author,double price,String isbn)
    {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
    }

    public String toString()
    {
        return "Title = " + title + "\n" + "Author = " + author + "\n" + "Price = " + price + "\n" + "ISBN = " + isbn + "\n";
    }

    public Book getInput() throws InvalidAmountException
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the book title: ");
        String name = sc.nextLine();
        System.out.println("Enter the book author: ");
        String author = sc.nextLine();
        System.out.println("Enter the book price: ");
        double price = sc.nextDouble();
        sc.nextLine();
        if(price<=0)
        {
            throw new InvalidAmountException("Amount cant be negative or zero!");
        }
        System.out.println("Enter the isbn number: ");
        String isbn = sc.nextLine();
        return new Book(name, author, price, isbn);
    }
}

class Library{
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b)
    {
        books.add(b);
    }

    public void removeBook(String isbn)
    {
        for(Book b: books)
        {
            if(b.isbn.equals(isbn))
            {
                books.remove(b);
            }
        }
    }

    public Book searchByTitle(String title)
    {
        for(Book b:books)
        {
            if(b.title.equalsIgnoreCase(title))
            {
                return b;
            }
        }
        return null;
    }

    public void displayBooks()
    {
        for(Book b:books)
        {
            System.out.println(b);
        }
    }

    public ArrayList<Book> filterByAuthor(String author)
    {
        ArrayList<Book> result = new ArrayList<>();
        for(Book b: books)
        {
            if(b.author.equalsIgnoreCase(author))
            {
                result.add(b);
            }
        }
        return result;
    }
}

public class LibraryApp
{
    public static void main(String argv[])
    {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        Book book = new Book();
        lib.addBook(new Book("Java programming","Jack Sparrow",500,"B24"));
        System.out.println("Enter the number of books to enter: ");
        int num = sc.nextInt();
        for(int i=0;i<num;i++)
        {
            try
            {
                lib.addBook(book.getInput());
            }
            catch(InvalidAmountException e)
            {
                System.out.println("Caught exception: " + e.getMessage());
                i--;
            }
        }
        lib.displayBooks();
        sc.nextLine();

        /*System.out.println("Enter the isbn number of the book to remove: ");
        String isbn = sc.nextLine();
        lib.removeBook(isbn);
        lib.displayBooks();*/

        System.out.println("Enter the title to search for: ");
        String title = sc.nextLine();
        Book searchBook = lib.searchByTitle(title);
        if(searchBook!=null)
        {
            System.out.println(searchBook.toString());
        }
        else
        {
            System.out.println("Book not found!");
        }

        System.out.println("Enter the author name to filter: ");
        String name = sc.nextLine();
        ArrayList<Book> authorBook = lib.filterByAuthor(name);

        for(Book b:authorBook)
        {
            System.out.println(b);
        }
        sc.close();
    }
}