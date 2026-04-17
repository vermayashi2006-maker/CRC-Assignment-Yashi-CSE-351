import java.util.*;
class Question66{
    static void val(int x){
        x = x + 10;
    }
    static void ref(int a[]){
        a[0] = a[0] + 10;
    }
        public static void main(String[] args){
        int x = 5;
        val(x);
        System.out.println(x);
        int a[] = {5};
        ref(a);
        System.out.println(a[0]);
    }
}