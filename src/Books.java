public class Books implements Printable  {
    String title;
    String Author;

    public Books(String title, String author)
    {
        this.Author = author;
        this.title = title;
    }

    @Override
    public void printDetails() {
        System.out.println("Title :" + title);


    }
}
