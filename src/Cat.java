public class Cat extends Animal{

    public Cat(String name)
    {
        super(name);
    }

    @Override
    public void makeSOund()
    {
        System.out.println("meow");
    }
}
