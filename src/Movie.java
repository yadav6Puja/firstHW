public class Movie implements Printable{
    String title;
    String director;

    public Movie(String title, String director)
    {
        this.director =director;
        this.title =title;
    }
    @Override
    public void printDetails() {
        System.out.println(director);
        System.out.println(title);
    }
}
