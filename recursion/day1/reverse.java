public class reverse {
    static int i=0;
     static String str = "";
    static String reverse(String a){
        if(i==a.length()) return str;
        char ch =a.charAt(i);
        i++;
        reverse(a);
        str+=ch;
        return "";
    }

    public static void main(String[] args) {
        reverse("abcde");
        System.out.println(str);

    }
}
