public class Practice{
  public static void main(String args[]){

        int a=8;
        int b=9;
        String re=check( a, b);
        System.out.println(re);
  }
   
static  String check(int a,int b){
            String result;
           if (a==b)
               result="equal";
           else
               result="unequal";

         return result;
}
}
       