public class Book extends Library implements Borrowable{
    String author;

    public Book(String author){
        this.author = author;
    }
    @Override
    void getInfo() {
        System.out.println("Author :" + author);

    }

    @Override
    public String borrow() {
        return "Book is borrow";
    }

    @Override
    public String returnItem() {
        return "This item is return by user";
    }
}
