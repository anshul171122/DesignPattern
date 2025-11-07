package Structural.Proxy;

import java.util.HashSet;

public class ProxyInternet implements Internet {
    HashSet<String> bannedSite=new HashSet<>();
    public ProxyInternet()
    {
        bannedSite.add("abc.com");
        bannedSite.add("hi.com");
    }
    Realinternet realinternet=new Realinternet();

    @Override
    public void ConnectToInternet(String site){
        if (bannedSite.contains(site))
            System.out.println("Can't connect to "+site);

        else {
            realinternet.ConnectToInternet(site);
        }
    }

    }



