package Behavioral.Observer;

import java.util.ArrayList;
import java.util.List;


public class Channel {
    List<Observer> subscribers=new ArrayList<>();
    public void subscribe(Observer observer)
    {
        subscribers.add(observer);
    }
    public void unsubscribe(Observer observer)
    {
        subscribers.remove(observer);
    }
    public void updateObservers(String message)
    {
        for(Observer subscriber: subscribers)
        {
            subscriber.notification(message);
        }
    }
}
