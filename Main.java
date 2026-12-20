/*
@FunctionalInterface
interface Calculator{
    int max(int a,int b);
}
class Main{
    public static void main(String[] args){
        Calculator calc=(a,b)->Math.max(a,b);
        System.out.println(calc.max(10,8));
    
    }
}
*/
/*
import java.util.function.Predicate;
class Main{
    public static void main(String[] args){
        Predicate<Integer> isPositive=(test)->(test>0);
        Predicate<Integer> isEven=(test)->(test%2==0);
        Predicate<Integer> isPositiveEven=isPositive.and(isEven);
        System.out.println(isPositiveEven.test(10));
        System.out.println(isPositiveEven.test(-3));
    
    
    }
}
*/
/*
import java.util.ArrayList;

class Main{
    public static void main(String[] args){
        ArrayList<String> city=new ArrayList<>();
        city.add("Tokyo");
        city.add("Japan");
        city.add("New York");
        city.add("Cairo");
        city.add("Baku");
        city.forEach(name->System.out.println(name));

        
        
        
         }

}
*/
/*
import java.util.ArrayList;

class Main{
    public static void main(String[] args){
        ArrayList<Integer> numbers=new ArrayList<>();
        numbers.add(35);
        numbers.add(109);
        numbers.add(57);
        numbers.add(718);
        numbers.removeIf(number-> number<50);

    }
}
*/
/*
class Main{
    public static void main(String[] args){
        Runnable task=()->System.out.println("Java Lambda is working!");
        task.run();
      }


}
*/
