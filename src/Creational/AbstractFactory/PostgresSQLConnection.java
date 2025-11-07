package Creational.AbstractFactory;

public class PostgresSQLConnection implements ConnectToDB {
    @Override
    public void connectToDB() {
        System.out.println("Connecting to Postgres");
    }


}
