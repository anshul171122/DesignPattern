package Creational.AbstractFactory;

public class MySQLFactory implements AbstractFactory{
    @Override
    public QueryExecutor createQueryExecutor(){
        System.out.println("Creating QueryExecutor");
        return new MySQLExecuteQuery();
    }
    @Override
    public ConnectToDB createConnectToDB(){
        System.out.println("Creating ConnectToDB");
        return new MySQLConnectToDB();
    }
}
