package Test;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

public class Test {
    public static void main(String[] args) {

        String[] amigos = { "jonn", "mihu", " pepe", "elcuchi"};
        ArrayList<String> friend = new ArrayList<>(Arrays.asList("jonn", "mihu", "elcuchii", "mamamia"));


        System.out.println(amigos[2]);
        System.out.println(friend.get(1));

        System.out.println(amigos.length);

    }

}
