import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Lists {
    public static void main(String[] args) {
    ArrayList<String> list = new ArrayList<>();  //use of arraylist
        list.add("Nishchal");
        list.add("Acharya");
        list.add("Java");

        for (String name : list) {
        System.out.println(name);
    }

    HashMap<Integer,String>hash=new HashMap<>();//use of hashmap which is used to store key value pairs
        hash.put(1,"A");
        hash.put(2,"B");
        hash.put(3,"C");

        System.out.println(hash.get(1));


    HashSet<String> hashSet=new HashSet<>(); // use of hashset to store and display unique values
    hashSet.add("Nishchal");
    hashSet.add("Acharya");

        System.out.println(hashSet);
    }
}
