public class Rectangle {
    int width;
    int height;
    int area;
    int perimeter;

    public Rectangle(int width, int height)
    {
        this.width = width;
        this.height = height;
    }

    public int area(int width, int height)
    {
        area = width * height;

        return area;
    }

    public int perimeter(int width, int height)
    {
        perimeter = 2* (width + height);

        return perimeter;
    }
}
