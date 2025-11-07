package Structural.Proxy;

public class Realinternet implements Internet {
    @Override
    public void ConnectToInternet(String site) {
        System.out.println("Connected to Internet"+site);
    }
}
