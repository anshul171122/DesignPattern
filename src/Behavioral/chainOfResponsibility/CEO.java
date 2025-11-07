package Behavioral.chainOfResponsibility;

public class CEO extends Handler{
    @Override
    public void sendRequest(String req){
        System.out.println("CEO can handle");
    }
}
