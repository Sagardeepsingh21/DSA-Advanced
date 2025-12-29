public class linear_search {
    public static int linearsearch(int number[],int key){
            for(int i=0;i<=number.length;i++){
                if(key==number[i]){
                    return i;
                }
            }
            return -1;
    }
    public static void main(String[] args) {
        int number[]={12,14,15,10,46,18,19,40};
        int key=19;
        
        int index=linearsearch(number, key);
        if(index==-1){
            System.out.println("Not found");
        }else{
            System.out.println("Key found at "+index);
        }
    }
}
