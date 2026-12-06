class Books {
    int bookId;
  String bookName;
    String bookAuthor;
  int yearOfPub;
    double price;
  String status;
    void addNewBooks() {
      System.out.println("new book added");
    }
  void deleteBooks() {
        System.out.println("book deleted");
  }
    void displayBookDetails() {
      System.out.println("book name: " + bookName);
        System.out.println("author: " + bookAuthor);
      System.out.println("price: " + price);
    }
  void inquiryBook() {
        System.out.println("checking book details");
  }
}
class Librarian {
    int id;
  String name;
    void searchBook(String name) {
      System.out.println("searching book: " + name);
    }
  void verifyMember(int id) {
        System.out.println("member verified: " + id);
  }
    void orderBooks() {
      System.out.println("books ordered");
    }
  void sellBooks() {
        System.out.println("book sold");
  }
}
class Publisher {
    int id;
  String name;
    String address;
  int phoneNo;
    void addPub() {
      System.out.println("publisher added");
    }
  void modifyPub() {
        System.out.println("publisher updated");
  }
    void deletePub() {
      System.out.println("publisher deleted");
    }
  void orderStatus() {
        System.out.println("checking order status");
  }
}
class User {
    int userId;
  String userName;
    String userAddress;
  int phoneNo;
    void returnBooks() {
      System.out.println("book returned");
    }
  void payFine(int amount) {
        System.out.println("fine paid: " + amount);
  }
    void addNewUser() {
      System.out.println("new user added");
    }
  void deleteUser() {
        System.out.println("user deleted");
  }
    void updateDetails() {
      System.out.println("user details updated");
    }
  void bookPurchase() {
        System.out.println("book purchased");
  }
}
public class Library1 {
    public static void main(String[] args) {
      Books b = new Books();
        Librarian l = new Librarian();
      Publisher p = new Publisher();
        User u = new User();
      b.bookName = "java programming";
        b.bookAuthor = "john";
      b.price = 500;
        b.addNewBooks();
      b.displayBookDetails();
        l.searchBook("java programming");
      l.verifyMember(101);
        p.addPub();
      u.bookPurchase();
        u.returnBooks();
      u.payFine(100);
    }
}