import Behavioral.Observer.Channel;
import Behavioral.Observer.Subscriber;
import Behavioral.Strategy.CreditCard;
import Behavioral.Strategy.PaymentStrategy;
import Behavioral.Strategy.ShoppingCart;
import Behavioral.Strategy.UPI;
import Creational.AbstractFactory.*;
import Creational.Builder.Student;
import Creational.Singleton.Singleton;
import Structural.Adapter.AudioPlayer;
import Structural.Bridge.*;
import Structural.Decorator.Coffee;
import Structural.Decorator.MilkCoffee;
import Structural.Decorator.basicCoffee;
import Structural.Proxy.Internet;
import Structural.Proxy.ProxyInternet;
import Behavioral.chainOfResponsibility.CEO;
import Behavioral.chainOfResponsibility.Director;
import Behavioral.chainOfResponsibility.Handler;
import Behavioral.chainOfResponsibility.Manager;

public class Main {
    public static void main(String[] args) {
        System.out.println("Builder");
        Student student = Student.getBuilder().setAge(23).setFatherName("Kohli").setSchool("school").build();
        System.out.println(student);
        System.out.println("----------------------------------------");
        System.out.println("AbstractFactory");
        AbstractFactory abstractFactory;
        abstractFactory = new MySQLFactory();
        ConnectToDB connectToDBMySql= abstractFactory.createConnectToDB();
        QueryExecutor queryExecutorMysql = abstractFactory.createQueryExecutor();
        connectToDBMySql.connectToDB();
        queryExecutorMysql.execute();

        abstractFactory=new PostgressFactory();
        ConnectToDB connectToDBpostgress= abstractFactory.createConnectToDB();
        QueryExecutor queryExecutorpostgress = abstractFactory.createQueryExecutor();
        connectToDBpostgress.connectToDB();
        queryExecutorpostgress.execute();
        System.out.println("----------------------------------------");
        System.out.println("Singleton");

        Singleton singleton=Singleton.getInstance();
        System.out.println(singleton);
        Singleton singleton1=Singleton.getInstance();
        System.out.println(singleton1);

        System.out.println("----------------------------------------");

        System.out.println("Adapter");

        AudioPlayer audioPlayer= new  AudioPlayer();
        audioPlayer.play("Wav","karanaujla");
        audioPlayer.play("mp3","Sidhu Moosewala");
        System.out.println("----------------------------------------");

        System.out.println("Bridge");

        Device device= new AC();
        Remote remote= new BasicRemote(device);
        remote.toggle();
        remote = new AdvancedRemote(new TV());
        remote.toggle();
        System.out.println("----------------------------------------");

        System.out.println("Decorator");

        Coffee coffee= new MilkCoffee(new basicCoffee());
        System.out.println(coffee.getName());
        System.out.println(coffee.getPrice());

        System.out.println("----------------------------------------");

        System.out.println("Proxy");
        Internet internet=new ProxyInternet();
        internet.ConnectToInternet("Ans.com");
        internet.ConnectToInternet("abc.com");

        System.out.println("----------------------------------------");

        System.out.println("chain Of responsibility");
        Handler manager = new Manager();
        Handler ceo = new CEO();
        Handler director = new Director();
        manager.setNextHandler(director);
        director.setNextHandler(ceo);
        manager.sendRequest("salary");

        System.out.println("----------------------------------------");

        System.out.println("Observer");

        Subscriber s1=new Subscriber("Anshul");
        Subscriber s2=new Subscriber("Sunil");
        Subscriber s3=new Subscriber("Komal");
        Channel channel=new Channel();
        channel.subscribe(s1);
        channel.subscribe(s2);
        channel.subscribe(s3);
        channel.updateObservers("new Vid uploaded");
        channel.unsubscribe(s3);
        channel.updateObservers("Keep subscribing");
        System.out.println("----------------------------------------");

        System.out.println("Strategy");

        ShoppingCart shoppingCart=new ShoppingCart(new UPI());
        ShoppingCart shoppingCart1=new ShoppingCart(new CreditCard());
        shoppingCart1.checkout();
        shoppingCart.checkout();


    }
}
