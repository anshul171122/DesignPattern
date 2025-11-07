package Creational.AbstractFactory;

public class MySQLExecuteQuery implements QueryExecutor{

    @Override
    public void execute() {
        System.out.println("Executing MySQL");
    }
}
