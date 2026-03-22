public class uniquePath {

    static int path(int m, int n){
        if(m==1 || n==1) return 1;

        return path(m-1,n) + path(m, n-1);
    }
    

    public static void main(String[] args) {
        System.out.println(path(3, 7));
    }
}


/*
mXn grid of path. 
a person standing on 1,1 and wants to reach to m,n
find unique path counts 
only right and down movement allowed



observation
    from anywhere m+n distance to reach from start to end
    choose anypath reach by m+n distance

    

*/