package Behavioral.chainOfResponsibility;

public class Director extends Handler {
    @Override
    public void sendRequest(String req) {
        if (req.equals("salary")) {
            System.out.println("salary handeled by director");
        }
        else
            {
            nextHandler.sendRequest(req);
            }
    }
}
