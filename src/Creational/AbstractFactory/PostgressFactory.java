package Creational.AbstractFactory;

public class PostgressFactory implements AbstractFactory{
    @Override
    public ConnectToDB createConnectToDB(){
        System.out.println("Creating ConnectToDB");
        return new PostgresSQLConnection();
    }
    @Override
    public QueryExecutor createQueryExecutor(){
        System.out.println("Creating QueryExecutor");
        return new PostgressSQLExecuteQuery();
    }
}
