public class PreinPost {
    public static void main(String[] args) {
        pip(3);
         
    }

    static  void pip(int num){
        if(num==0) return;
        System.out.print(num+" ");
        pip(num-1);
        System.out.print(num+" ");
        pip(num-1);
        System.out.print(num+" ");
    }
}
