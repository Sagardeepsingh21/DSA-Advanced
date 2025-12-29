import java.util.ArrayList;
import java.util.Collections;
public class arraylistQ {
    public static void swaps(ArrayList<Integer> list, int idx1,int idx2){
        int temp=list.get(idx1);
        list.set(idx1,list.get(idx2));
        list.set(idx2,temp);
    }
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(6);
        list.add(4);
        list.add(5);

        // sorting 
        System.out.println(list);
        Collections.sort(list);// in acending
        System.out.println(list);
        // in desending 
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);

        
        
       //swap Arraylist
        // int idx1=4,idx2=3;
        // System.out.println(list);
        // swaps(list,idx1,idx2);
        // System.out.println(list);

        // reverse of the arraylist
        // for(int i=list.size()-1;i>=0;i--){
        //     System.out.println(list.get(i));
        // }
        // System.out.println();

        // max value in the arraylist

        // int max=Integer.MIN_VALUE;
        // for(int i=0;i<list.size();i++){
        //     // if(max<list.get(i)){
        //     //     max=list.get(i);
        //     // }
        //     max=Math.max(max,list.get(i));
        // }
        // System.out.println("The max value in the array list is:"+max);
        


    }
}
