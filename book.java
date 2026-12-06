class book {
    String title;
  String author;
    book(String title) {
      this.title = title;
    }
  book(String title, String author) {
        this.title = title;
      this.author = author;
    }
    void display() {
      System.out.println("book title: " + title);
        System.out.println("author: " + author);
    }
    public static void main(String[] args) {
      book b1 = new book("java programming");
        book b2 = new book("oop concept", "john");
      b1.display();
        b2.display();
    }
}