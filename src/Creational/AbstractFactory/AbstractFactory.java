package Creational.AbstractFactory;

public interface AbstractFactory {
    ConnectToDB createConnectToDB();
    QueryExecutor createQueryExecutor();

}
