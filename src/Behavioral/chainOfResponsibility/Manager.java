package Behavioral.chainOfResponsibility;

public class Manager extends Handler {
    @Override
    public void sendRequest(String req) {
        if (req.equals("leaves")) {
            System.out.println("leaves approved by Manager");
        }
        else {
            nextHandler.sendRequest(req);
        }
    }
}

