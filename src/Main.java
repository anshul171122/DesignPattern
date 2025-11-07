import Creational.AbstractFactory.*;
import Creational.Builder.Student;
import Creational.Singleton.Singleton;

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

    }
}
