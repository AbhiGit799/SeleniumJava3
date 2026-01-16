import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> alist = new ArrayList();

        alist.add("apple");
        alist.add("banana");
        alist.add("cherry");
        alist.add("mango");
        alist.add("apple");

        System.out.println(alist);

        alist.remove("apple");

        System.out.println(alist);

        if (alist.contains("orange"))
        {
            System.out.println("Orange Found");
        }else
        {
            System.out.println("Orange Not Found");
        }

        System.out.println("Size of ArrayList = "+alist.size());

        for (String i:alist)
        {
            System.out.println(alist.indexOf(i) +" "+i);
        }
    }
}
