import java.util.*;

enum CoachClass{
    Sleeper,
    AC,
    FirstClass
}

class Bogie{

    String id;
    CoachClass type;
    int capacity;

    Bogie(String id, CoachClass type, int capacity){
        this.id = id;
        this.type = type;
        this.capacity = capacity;
    }

    public String toString(){
        return id + " - " + type + " - Capacity:" + capacity;
    }
}

public class TrainApp {

    static LinkedList<Bogie> train = new LinkedList<>();
    static HashMap<String,String> bogieDetails = new HashMap<>();

    public static void main(String[] args){

        bogieDetails.put("Sleeper","72 passengers");
        bogieDetails.put("AC","50 passengers");
        bogieDetails.put("FirstClass","30 passengers");

        train.add(new Bogie("B1", CoachClass.Sleeper,72));
        train.add(new Bogie("B2", CoachClass.AC,50));
        train.add(new Bogie("B3", CoachClass.FirstClass,30));

        System.out.println("Train Composition:");

        for(Bogie b : train){
            System.out.println(b);
        }

        System.out.println("\nBogie Details:");

        for(String key : bogieDetails.keySet()){
            System.out.println(key + " -> " + bogieDetails.get(key));
        }
    }
}