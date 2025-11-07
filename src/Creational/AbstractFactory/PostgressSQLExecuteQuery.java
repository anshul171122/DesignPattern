package Creational.AbstractFactory;

public class PostgressSQLExecuteQuery implements QueryExecutor{
    @Override
    public void execute() {
        System.out.println("Executing Postgres");
    }
}
