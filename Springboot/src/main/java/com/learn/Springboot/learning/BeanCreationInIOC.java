package com.learn.springboot.learning;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.xml.stream.events.Characters;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
@Lazy
class lazyBean {
    public lazyBean(){
        System.out.println("lazyBean created");
    }

    public void process(){
        System.out.println("processing");
    }
}

@Component
class EagerBean{

    public final lazyBean  lazyBean;

    @Autowired
    public EagerBean(lazyBean lazyBean){
        this.lazyBean = lazyBean;
        System.out.println("EagerBean created");
    }

    @PostConstruct
    public void afterCreation(){
        System.out.println("EagerBean created");
    }

    @PreDestroy
    public void preDestroy(){
        System.out.println("In PreDestroy");
    }

    public void process(){
        lazyBean.process();
    }
}

public class BeanCreationInIOC {
//    public static void main(String[] args) {
//        EagerBean eagerBean = new EagerBean();
//        eagerBean.process();
//    }
}



@Component
class CircularDependencyBean1{

    @Autowired
    private CircularDependencyBean2 circularDependencyBean2;

    public CircularDependencyBean1(){
        System.out.println("CircularDependencyBean1 created");
    }

    @PostConstruct
    public void process(){
        System.out.println("In postConstruct of CircularDependencyBean1" + circularDependencyBean2);
    }
}

@Component
class CircularDependencyBean2{

    @Lazy
    @Autowired
    private CircularDependencyBean1 circularDependencyBean1;

    public CircularDependencyBean2(){
        System.out.println("CircularDependencyBean2 created");
    }

//    @PostConstruct
//    public void process(){
//        System.out.println("In postConstruct of CircularDependencyBean2" + circularDependencyBean1);
//    }
}


interface ParentInterface{}

@Component
class child1 implements ParentInterface{
    public child1(){
        System.out.println("child1 created");
    }
}

//@Primary
@Component
class child2 implements ParentInterface{
    public child2(){
        System.out.println("child2 created");
    }
}

@Component
class AnotherClassWhichHasTheDependencyOnParentInterface{

    @Qualifier("child2")
    @Autowired
    private ParentInterface parentInterface;

    public AnotherClassWhichHasTheDependencyOnParentInterface(){
        System.out.println("AnotherClassWhichHasTheDependencyOnParentInterface created");
    }
}

@Component
@ConditionalOnProperty(prefix = "mySql", value = "enabled", havingValue = "true", matchIfMissing = false)
class MySqlBean{
    public MySqlBean(){
        System.out.println("MySqlBean created");
    }
}

@Component
@ConditionalOnProperty(prefix = "noSql", value = "enabled", havingValue = "true", matchIfMissing = false)
class NoSqlBean{
    public NoSqlBean(){
        System.out.println("NoSqlBean created");
    }
}

@Component
class ConditionOnPropertyBean{

    @Autowired(required = false)
    MySqlBean mySqlBean;

    @Autowired(required = false)
    NoSqlBean noSqlBean;

    public ConditionOnPropertyBean(){
        System.out.println("ConditionOnPropertyBean created");
    }

    @PostConstruct
    public void test(){
        System.out.println("ConditionOnPropertyBean Created");
        System.out.println("MySqlBean " + ((Objects.isNull(mySqlBean)) ? "null" : mySqlBean.hashCode()));
        System.out.println("NoSqlBean " + ((Objects.isNull(noSqlBean)) ? "null" : noSqlBean.hashCode()));
    }
}

@Component
class LoadProfile{

    @Value("${userName}")
    private String userName;

    @Value("${userPassword}")
    private String password;

    @PostConstruct
    public void init(){
        System.out.println("LoadProfile created from config");
        System.out.println("UserName: " + userName + ", Password: " + password);
    }
}


@Component
@Profile("dev")
class DevProfile{
    public DevProfile(){
        System.out.println("DevProfile created");
    }
}

@Component
@Profile("prod")
class ProdProfile{
    public ProdProfile(){
        System.out.println("ProdProfile created");
    }
}

@Component
@Profile("uat")
class UatProfile{
    public UatProfile(){
        System.out.println("UatProfile created");
    }
}


@Component
@Aspect
class AspectClass{

    @Before("execution(* com.learn.springboot.controller.UserController.testPathVariable(..))")
    public void test(){
        System.out.println("Aspet oriented Programming");
    }
}



class ArandonClass{
    public void test(){
        System.out.println("ArandonClass created");
    }
}

class AnotherClass extends ArandonClass{
    public void test2(){
        System.out.println("AnotherClass created");
    }
}

class mainRandom {
        AnotherClass anotherClass = new AnotherClass();
        ArandonClass arandonClass = new AnotherClass();

        void test3(){
            anotherClass.test2();
//            arandonClass.test2();
        }

        BigDecimal bigDecimal = new BigDecimal(123);
}



class TestMain{
    public static void main(String[] args) {
        List arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add("Geek"); // no compiler error

        List<Integer> arrayList2 = new ArrayList();
        arrayList2.add(1);
//        arrayList2.add("Geek"); // compiler error


        class genericClass <T extends Number, R>{
            private T t;
            private R r;

            public T test(){
                return t;
            }

            public void setR(R r){
                this.r = r;
            }
        }
        genericClass<Integer, String> genericClass = new genericClass();
        genericClass<Double, String> genericClass2 = new genericClass();
        genericClass<Float, String> genericClass3 = new genericClass();
        genericClass<BigInteger, String> genericClass4 = new genericClass();
//        genericClass<String, String> genericClass5 = new genericClass(); // compiler error


    }
}

class Vehicle{
    public void  test(){
        System.out.println("Vehicle created");
    }
}

class Car extends Vehicle{
    public void  test(){
        System.out.println("Car created" + this.hashCode());
    }
}

class Bus extends Vehicle{
    public void  test(){
        System.out.println("Bus created" + this.hashCode());
    }
}


class GenericClass{

    static void addBus(List<? super Bus> busList){
        busList.add(new Bus());
    }

    static void addCar(List<? super Car> busList){
        busList.add(new Car());
    }

    static void test(List<? extends Vehicle> vehicleList){
        for(Vehicle vehicle : vehicleList){
            vehicle.test();
        }
    }

    public static void main(String[] args) {
        List<Car> carList = new ArrayList<>();
        addCar(carList);
        addCar(carList);

        List<Bus> busList = new ArrayList<>();
        addBus(busList);
        addBus(busList);

        test(carList);
        test(busList);

    }

}


class SingletonClass{
    private static volatile SingletonClass singletonClass;
    private SingletonClass(){}

    static public SingletonClass getSingletonInstance(){
        if(singletonClass == null){
            synchronized(SingletonClass.class){
                if(singletonClass == null){
                    singletonClass = new SingletonClass();
                }
            }
        }
        return singletonClass;
    }
}

class testSingletonClass{
    public static void main(String[] args) throws InterruptedException {

        Set<SingletonClass> set = new HashSet<>();

        Thread t1 = new Thread (() -> {
            for(int i = 0; i < 100; i++){
                set.add(SingletonClass.getSingletonInstance());
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i = 0; i < 100; i++){
                set.add(SingletonClass.getSingletonInstance());
            }
        });

        Thread t3 = new Thread(() -> {
            for(int i = 0; i < 100; i++){
                set.add(SingletonClass.getSingletonInstance());
            }
        });

        t1.start();
        t2.start();
        t3.start();

        t2.join();
        t1.join();
        t3.join();

        System.out.println(set.size());
    }
}


class WithoutVolatileClass{
    static volatile boolean keepRunning = true;

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread (() -> {
            while (keepRunning) {
                // keep running
            }
        });

        t1.start();

        Thread.sleep(1000);
        keepRunning = false;
        System.out.println("Updating the value of keepRunning " + keepRunning + " So... t1 thread should stop");
    }
}

class Address{
    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public Address(String street) {
        this.street = street;
    }

    private String street;
}

final class ImmutablePersonClass{
    public String getName() {
        return name;
    }

    public Address getAddress() {
        return new Address(this.address.getStreet());
    }

    private final String name;
    private final Address address;

    public ImmutablePersonClass(String name, Address address){
        this.name = name;
        this.address = new Address(address.getStreet());
    }

}

class TestImmutablePersonClass{
    public static void main(String[] args) {
        Address oldAddress = new Address("Old Address");
        ImmutablePersonClass immutablePersonClass = new ImmutablePersonClass("Aman", oldAddress);
        System.out.println(immutablePersonClass.getName());
        System.out.println(immutablePersonClass.getAddress().getStreet());

        Address address = immutablePersonClass.getAddress();
        address.setStreet("Street2");

        System.out.println(immutablePersonClass.getName());
        System.out.println(immutablePersonClass.getAddress().getStreet());

        oldAddress.setStreet("Street3");
        System.out.println(immutablePersonClass.getName());
        System.out.println(immutablePersonClass.getAddress().getStreet());
    }
}

@FunctionalInterface
interface ABC{
    void test(String s);
}

class TestFunctionalInterface{

    public static void main(String[] args) {
        ABC abc = new ABC() {
            @Override
            public void test(String s) {
                System.out.println(s);
            }
        };
        abc.test("test");

        ABC abc2 = (s) -> System.out.println(s);
        abc2.test("test2");

        Predicate<Integer> predicate = (i) -> i % 2 == 0;
        Predicate<Integer> predicate2 = i -> i > 10;
        System.out.println(predicate.and(predicate2).test(10));
        System.out.println(predicate.and(predicate2).test(12));
        System.out.println(predicate.and(predicate2).test(13));

        Consumer<Integer> consumer = (i) -> System.out.println("final" + i);
        Consumer<Integer> consumer2 = (i) -> System.out.println("Second " + i);
        Consumer<Integer> consumer3 = (i) -> System.out.println("First " + i);

        consumer3.andThen(consumer2).andThen(consumer).accept(1);

        Function<String, Integer> function = (s) -> s.length();
        System.out.println(function.apply("Hello"));

        Supplier<Integer> supplier = () -> {
            return (int) (Math.random() * 101);
        };
        System.out.println(supplier.get());

    }
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface MyAnnotation{
}

@MyAnnotation
class CustomAnnotation{}

class Collection{
    public static void main(String[] args) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(11);
        priorityQueue.add(2);
        priorityQueue.add(3);
        System.out.println(priorityQueue.poll());
        System.out.println(priorityQueue.poll());
        System.out.println(priorityQueue.poll());
        System.out.println(priorityQueue.poll());

        List<Integer> list = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();

        Deque<Integer> q1 = new ArrayDeque<>();
        Queue<Integer> q2 = new PriorityQueue<>();


        Set<Integer> set = new HashSet<>();
        Set<Integer> set2 = new LinkedHashSet<>();
        Set<Integer> set3 = new TreeSet<>();

        Map<Integer, Integer> map = new HashMap<>();
        Map<Integer, Integer> map2 = new LinkedHashMap<>();
        Map<Integer, Integer> map3 = new Hashtable<>();
        Map<Integer, Integer> map4 = new TreeMap<>();

    }
}


class ThreadPoolExecutorClass{

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ThreadPoolExecutor threadPoolExecutor =
                new ThreadPoolExecutor(2, 4,1000,
                        TimeUnit.MICROSECONDS, new ArrayBlockingQueue<>(10));

        ThreadPoolExecutor threadPoolExecutor2 =
                new ThreadPoolExecutor(2, 4,1000,
                        TimeUnit.MICROSECONDS, new LinkedBlockingQueue<>());

        threadPoolExecutor.allowCoreThreadTimeOut(true);

        Future<String> future = threadPoolExecutor.submit(()->{
            try {
                System.out.println("Before shutdown");
                Thread.sleep(3000);
                System.out.println("Active Now");
                return "Test String";
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        System.out.println(future.get());
        Thread.sleep(4000);
        System.out.println(future.get());

        ExecutorService executorService = Executors.newSingleThreadExecutor();


        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getName());
                return "Test String";
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, threadPoolExecutor).thenApply((String) -> {
            System.out.println(Thread.currentThread().getName());
            return "Test String".toLowerCase();
        });


        System.out.println(future1.get());
    }
}

class EffectiveFinalVariable{
    public static void main(String[] args) {
        int num = 100;
        System.out.println(num);
        StringBuffer stringBuffer = new StringBuffer();

        Thread t1 = new Thread(() -> {
//            num=100;
            for (int i = 0; i < 100; i++) {
                stringBuffer.append('a');
            }
            System.out.println(Thread.currentThread().getName());
            System.out.println(num);
        });

        t1.start();

//        num = 200; // this creates compiler error
    }
}

class BooleanNull{
    public static void main(String[] args) {
        Boolean active = true;

        if(Boolean.TRUE.equals(active)){
            System.out.println("True " + active);
        }else {
            System.out.println(active);
        }

    }
}

class Employee{
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private int id;
    public Employee(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        Employee employee = (Employee)obj;
        if(employee.getId() == this.id && employee.getName().equals(this.name)) {
            return true;
        }
        return false;
    }
}


class Emp implements Comparable{
    private int id;

    public Emp(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public int compareTo(Object o) {
        Emp emp = (Emp)o;
        if(emp.getId() == this.id){
            return 0;
        }else if(emp.getId() > this.id){
            return 1;
        }
        return -1;
    }
}

class TestComparable{
    public static void main(String[] args) {
        Emp e1 = new Emp(12);
        Emp e2 = new Emp(2);
        Emp e3 = new Emp(33);
        Emp e4 = new Emp(4);

        List<Emp> empList = new ArrayList<>();
        empList.add(e1);
        empList.add(e2);
        empList.add(e3);
        empList.add(e4);
//        for(Emp e:empList){
//            System.out.println(e.getId());
//        }

        Collections.sort(empList);

        for(Emp e:empList){
            System.out.println(e.getId());
        }

        Collections.sort(empList, (e11, e22)->{
            if(e11.getId() == e22.getId()){
                return 0;
            }else if(e11.getId() < e22.getId()){
                return -1;
            }return 1;
        });

        for(Emp e:empList){
            System.out.println(e.getId());
        }


    }
}


class StreamClass{
    public static void main(String[] args) {
        String str = "Helloaaaaaaa World";

         List<String> charArr = Arrays.asList(str.split(""))
                 .stream()
                 .distinct()
                 .filter((s)-> !s.equalsIgnoreCase(" "))
                 .collect(Collectors.toList());

         System.out.println(charArr);

         List<Integer> l1 = Arrays.asList(1, 32, 3, 4, 535, 3, 39, 12, 100);

        System.out.println(l1);

        List<Integer> collect = l1.stream()
                .distinct()
                .sorted((a, b)->{
                    if(a == b){
                        return 0;
                    }else if(a < b){
                        return 1;
                    }else return -1;
                })
                .collect(Collectors.toList());
        System.out.println(collect);

        List<Integer> collect1 = l1.stream()
                .filter(a -> a % 2 != 0)
                .map(a -> a * a)
                .collect(Collectors.toList());

        System.out.println(collect1);

        List<Integer> collect2 = l1.stream()
                .skip(1)
                .limit(2)
                .collect(Collectors.toList());
        System.out.println(collect2);

        Optional<Integer> first = l1.stream()
                .distinct()
                .sorted()
                .skip(1)
                .findFirst();

        System.out.println(first.get());

        Map<Boolean, List<Integer>> collect3 = l1.stream()
                .collect(Collectors.partitioningBy(s -> s % 2 == 0));
        System.out.println(collect3);

    }
}