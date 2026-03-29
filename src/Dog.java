public class Dog extends Animal {

    public Dog(String name)
    {
        super(name);
       // this.name = name;
    }

    @Override
    public void makeSOund()
    {
        System.out.println("woof");
    }
}
