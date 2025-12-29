public class strings {
    // public static boolean isPalindrome(String str){
    //     for(int i=0;i<str.length()/2;i++){
    //         int n=str.length();
    //         if(str.charAt(i)!=str.charAt(n-1-i)){
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    // public static float getShortestpath(String path){
    //     int x=0,y=0;
    //     for(int i=0;i<path.length();i++){
    //         char dir= path.charAt(i);

    //         // north
    //         if(dir =='N'){
    //             y++;
    //         }else if(dir=='S'){
    //             y--;
    //         }else if(dir=='E'){
    //             x++;
    //         }else{
    //             x--;
    //         }   
    //     }
    //     int x2=x*x;
    //         int y2=y*y;
    //         return (float)Math.sqrt(x2+y2);
    
    // }

    // public static String toUppercase(String str){
    //     StringBuilder sb =new StringBuilder("");
    //     char ch =Character.toUpperCase(str.charAt(0));
    //     sb.append(ch);

    //     for(int i=1;i<str.length();i++){
    //         if(str.charAt(i)==' ' && i<str.length()-1){
    //             sb.append(str.charAt(i));
    //             i++;
    //             sb.append(Character.toUpperCase(str.charAt(i)));
    //         }else{
    //             sb.append(str.charAt(i));
    //         }
    //     }

    //     return sb.toString();
    // }
    
    public static void main(String[] args) {
        // String path="WNEENESENNN";
        // System.out.println(isPalindrome(str));
        // System.out.println(getShortestpath(path));
        // String str="hi, i am sagar";
        // System.out.println(toUppercase(str));
        StringBuilder sb=new StringBuilder("");
        for(char ch='a';ch<='z';ch++){
            sb.append(ch);
            
        }
        System.out.println(sb);
    }
}
