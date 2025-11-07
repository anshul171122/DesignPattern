package Creational.Singleton;

public class Singleton {
    public static Singleton instance;
    private Singleton(){
    }
    public static Singleton getInstance(){
        if(instance == null){
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }

        }
        else{
            System.out.println("instance already exists");
        }
        return instance;
    }
}
