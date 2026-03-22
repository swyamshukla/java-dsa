public class TowerHanoi {

    static void Hanoi(int num,char src,char helper,char dest){
        if(num==0) return;

        Hanoi(num-1, src, dest, helper );
         System.out.println(src+"==>"+helper);
         Hanoi(num-1, dest, helper, src );
        
    }
    
    public static void main(String[] args) { 
        
 Hanoi(4, 'A', 'C', 'B');
    }
}
