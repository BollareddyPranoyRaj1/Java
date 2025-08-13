import java.util.HashMap;

import java.util.Scanner;

public class BeatifulYear{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        while(!check(++num)){

        }
        System.out.println(num);
        
    }
    public static boolean check(int num){
        HashMap<Integer,Boolean> map=new HashMap<>();
        int year=num;
        while(year>0){
            int a=year%10;
            if(map.containsKey(a)){
                return false;
            }
            map.put(a,true);
            year/=10;
        }
        return true;
    }
}