//  Streams

//  Java 8 --> minimal code,functional programming
//  Java 8 --> lambda expression,Streams,Data& Time API

//  lambda expression
//  lambda expression is an anonymous function(no name, no return type, no access modifier)

//  Predicate --> Functional Interface (Boolean valued function) (checking purposes)

//  Function --> work for you

//  Consumer --> (accept()) only consumes

//  Supplier --> (get()) only gives

//  BiPredicate, BiConsumer, BiFunction

//  Method reference --> use method without invoking & in place of lambda expression

//can be done/using arrays,collection,stream.








package com.streams;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

       int [] a=new int[]{15,20,30,40,55,60,70,80,90,100};
       int val = Arrays.stream(a)
               .filter(t->t%2 == 0)
               .reduce(0,(c,e)->c+e);
        System.out.println(val);


//=====================================================================================================================

//        String [] a= new String[]{"Arvind","Akhil","Prashanth","Kiran","Raghu"};
//        Arrays.stream(a)
//                .filter(t->t.startsWith("A"))
//                .map(t->t.toLowerCase())
//                .forEach(t-> System.out.println(t));



//=====================================================================================================================

//        ArrayList<Integer> a = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
//        System.out.println(a);
//        a.stream()
//                .s orted((o1,o2)->o2-o1) //desc order
//                .skip(2)  // always use skip before limit only.
//                .limit(2)
//                .forEach(t-> System.out.println(t));



    }
}

//=====================================================================================================================


//        method reference
//        List<String> students =Arrays.asList("Ram","Shyam","Ganshyam");
//        students.forEach(x -> System.out.println(x));
//        students.forEach(System.out::println);

//        constructor reference
//        List<String> names = Arrays.asList("A","B","C");
//        List<MobilePhone> collect =  names.stream().map(MobilePhone :: new).collect(Collectors.toList());

//=====================================================================================================================

//        BiPredicate<Integer,Integer> biSumEven = (x,y) -> (x+y) % 2 ==0 ;
//        System.out.println(biSumEven.test(3,3));
//
//        BiConsumer<Integer,String> biConsumer=(x,y) -> {
//            System.out.println(x);
//            System.out.println(y);
//        };
//
//        BinaryOperator<Integer> b = (x,y) -> x + y;
//        System.out.println(b.apply(5,4));
//        BiFunction<String,String,Integer> biFunction =(x,y) -> (x + y).length();
//        System.out.println(biFunction.apply("aa","bc"));

//==============================================================================================

//        combined example

//        Predicate<Integer> predicate = x -> x%2 ==0;
//        Function<Integer,Integer> function = x -> x*x;
//        Consumer<Integer> consumer = x -> System.out.println(x);
//        Supplier<Integer> supplier = () -> 19;
//
//        if(predicate.test(supplier.get())){
//            consumer.accept(function.apply(supplier.get()));
//        }
//        else{ System.out.println("enter even number");}

//===========================================================================================================================

//        Consumer<Integer> print = x-> System.out.println(x);
//        print.accept(8);
//        List<Integer> list = Arrays.asList(1,2,3,4,5);
//        Consumer<List<Integer>> printList = x-> {
//            for(int i: x){
//                System.out.println(i);
//            }
//        };
//        printList.accept(list);

//===================================================================================================================

//        UnaryOperator<Integer> a = x -> 2*x;  //same
//        Function<Integer,Integer> doubleIt = x -> x*2;  //same
//        Function<Integer,Integer> tripleIt = x -> x*3;
//        System.out.println(doubleIt.andThen(tripleIt).apply(50));
//        System.out.println(tripleIt.andThen(doubleIt).apply(50)); //same working
//        System.out.println(doubleIt.compose(tripleIt).apply(50)); //same working
//        Function<Integer,Integer> identity=Function.identity();
//        Integer res2 = identity.apply(8);
//        System.out.println(res2); //returns the same value

//==========================================================================================================================

//    Thread t1 =new Thread(()-> {
//        });
//            System.out.println("hello");
//    class task implements Runnable{
//
//        @Override
//        public void run()  {
//            System.out.println("hello");
//        }
//    }
//        MathOperation sumOperation=(a,b)->a+b;
//        MathOperation subtraction=(a,b)->a-b;
//        int res = sumOperation.operate(1,2);
//        int res1 = subtraction.operate(1,2);
//        System.out.println(res);
//        System.out.println(res1);
//        Predicate<Integer> iseven=x->x %2 ==0;
//        System.out.println(iseven.test(5));
//        Predicate<String> isTrue=x -> x.startsWith("r");
//        System.out.println(isTrue.test("ram"));
//interface MathOperation{
//    int operate(int a, int b);
//}

//=============================================================================================================================================

//        List<Integer> list =new ArrayList<>(Arrays.asList(10,2,3,4,5,4,3,2,1));
//        Optional<Integer>res1=list.stream().max((a,b)->a.compareTo(b));
//        System.out.println(res1);
//        Optional<Integer>res2=list.stream().min((a,b)->a.compareTo(b));
//        System.out.println(res2);
//        Optional<Integer>res3=list.stream().findFirst();
//        System.out.println(res3);
//        boolean res4=list.stream().anyMatch(s->s<0);
//        System.out.println(res4);
//        boolean res5=list.stream().allMatch(s1->s1>0);
//        System.out.println(res5);

























