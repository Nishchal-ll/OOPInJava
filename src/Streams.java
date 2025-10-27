import java.util.*;
import java.util.stream.*;

public class Streams {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);   //here stream is used for filtering,mapping or sorting purpose
        list.add(8);

        ArrayList<Integer> even= list.stream().filter(x->x%2==0).collect(Collectors.toCollection(ArrayList::new));
        System.out.println(even);
    }
}
