public class reverseNumber {
    


    static void reverse(int num,int help){
        if(num==0) {
            System.out.println(help);
            return;
        } 
        int temp=num%10;
         help=help*10+temp;
        reverse(num/10,help);
    } 


    public static void main(String[] args) {
        int num =1234;
        int help =0;
      reverse(num,help);
    }
}
