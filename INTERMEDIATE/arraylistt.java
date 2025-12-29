import java.util.ArrayList;

public class arraylistt{
    public static void main(String[] args) {
        // ClassName Datatype objectName= new ClassName;
        ArrayList<Integer> list=new ArrayList<>();
        ArrayList<String> list1=new ArrayList<>();

        //operation in array list 
        // add operation 
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list1.add("this is a string");

        System.out.println(list);
        System.out.println(list1);

        // get operation
        int element2=list.get(2);
        System.out.println(element2);

        // remove element
        list.remove(2);
        System.out.println(list);

        // set
        list.set(2, 5);
        System.out.println(list);
        //list contain
        System.out.println(list.contains(23));

        //size of the array list
        System.out.println(list.size());

        //for loop on array list
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
    


    }
}
