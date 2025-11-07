package Creational.AbstractFactory;

public class MySQLConnectToDB implements ConnectToDB {
    @Override
    public void connectToDB() {
        System.out.println("Connecting to MySQL");
    }

}
