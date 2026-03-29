public  class Animal {
    String name;

    public Animal(String name) {
        this.name= name;
    }

    public void makeSOund()
    {
        System.out.println("Some generic sound");
    }


public void introduce()
{
    System.out.println("I 'm +" + name);
}
}


