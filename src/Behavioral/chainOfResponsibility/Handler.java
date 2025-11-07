package Behavioral.chainOfResponsibility;

public abstract class Handler {
    Handler nextHandler;
    public void setNextHandler(Handler nextHandler){
        this.nextHandler=nextHandler;
    }
    public abstract void sendRequest(String req);
}
