import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InsufficientFundsException {

        int [] arr ={7,6,4,8,8,1};
        Car car = new Car(120,"Toyato");
        car.displayInfo();

//        BankAccount bankAccount = new BankAccount(5000);
//        bankAccount.setBalance(-8945);
//
//        System.out.println(bankAccount.getBalance());


//        Rectangle rectangle = new Rectangle(56,78);
//        System.out.println(rectangle.area(5,6));
//        System.out.println(rectangle.perimeter(5,6));


//         Dog dog = new Dog("Dog");
//         Cat cat = new Cat("cat");
//
//         dog.introduce();
//         dog.makeSOund();
//         cat.introduce();
//         cat.makeSOund();


//        Student student = new Student("Alice");
//        student.display();
//
//        Student std = new Student("Alice",90);
//        std.display();

//
//        Counter c1 = new Counter();
//        System.out.println(c1.getCount());
//
//        Counter c2 = new Counter();
//        System.out.println(c2.getCount());
//
//         Circle circle = new Circle(28.12);
//         circle.describe();
//       // System.out.println(circle.area());
//
//        Triangle triangle = new Triangle(5,7);
//        triangle.describe();
//        Printable[] items = new Printable[2];
//
//        items[0] = new Books("Clean Code", "Robert Martin");
//        items[1] = new Movie("abc","def");
//
//        for (Printable num : items)
//        {
//            num.printDetails();
//        }
        //


        Library[] items = new Library[3];
        items[0] = new Book("Puja");
        items[1] = new Book("Raju");
        items[2] = new Magazine(6743);

        for(Library item : items)
        {
            item.getInfo();
        }
        // books.printDetails();
       // System.out.println(triangle.area());
        //// car.brand = "Toyota";
        //car.speed = 120;
       //
        // car.displayInfo(120,"Toyato");
       // System.out.println("speed :"+car.speed);
        Main  obj= new Main();
       // Main reverse = new Main();

       // System.out.println(obj.sum(arr));
       // System.out.println(Arrays.toString(obj.reverseArray(arr)));
       // System.out.println(Arrays.toString(obj.removeDuplicates(arr)));
       // System.out.println(obj.oddEven(arr));
//        Result res = obj.oddEven(arr);
//        System.out.println(res.even);
//        System.out.println(res.odd);
//        for(int num:arr)
//        {
//            System.out.println(num);
//        }

//        System.out.println(obj.findMaxStream(arr));
//        System.out.println(obj.findMinStream(arr));
//        System.out.println(obj.removeDuplicatesStream(arr));
//        System.out.println(obj.getOddEven(arr));
//        System.out.println(obj.avearge(arr));


        Wallet wallet = new Wallet();
        wallet.deposit(500);
        try {
            wallet.withdraw(300);
          //  System.out.println("Remaining balance");
        } catch (InsufficientFundsException e) {
            System.out.println("Insufficient Exception"+ e.getMessage());
        }

    }

    public  int findMax(int[] arr)
    {

        int max = Integer.MIN_VALUE;

        for(int i =0; i < arr.length; i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
            }
        }
       return max;

    }
    public int findMin(int[] arr)
    {
        int min = Integer.MAX_VALUE;

        for(int num :arr)
        {
            if (num < min)
            {
                min = num;
            }
        }
        return min;
    }

    public int sum(int[] arr)
    {
        int sum =0;
        for (int num : arr)
        {
            sum = sum + num;
        }
        return sum;
    }


    public Result oddEven(int[] arr)
    {
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();

        //List<Integer> odd = new ArrayList<>();

        for(int num: arr)
        {
            if(num % 2 == 0)
            {
               // System.out.println("even" + num);
                even.add(num);
            }
            else {
              //  System.out.println("odd"+  num);
                odd.add(num);
            }
        }
        return new Result(even,odd);
    }

    public int[] reverseArray(int[] arr)
    {
        int left =0;
        int right = arr.length -1;
        while(left < right)
        {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right]= temp;

            left++;
            right--;
        }
        return arr;
    }




    public int findMaxStream(int[] arr)
    {
        return Arrays.stream(arr).max().getAsInt();
    }
    public int findMinStream(int[] arr)
    {
        return Arrays.stream(arr).min().getAsInt();
    }
    public Map<Boolean,List<Integer>> getOddEven(int[] arr)
    {
        return Arrays.stream(arr).boxed().collect(Collectors.partitioningBy(n -> n % 2 == 0));
    }

    public List<Integer> removeDuplicatesStream(int[] arr)
    {
        return Arrays.stream(arr).boxed().distinct().collect(Collectors.toList());
    }

    public double avearge(int[] arr)
    {
        return  Arrays.stream(arr).average().getAsDouble();
    }

}
