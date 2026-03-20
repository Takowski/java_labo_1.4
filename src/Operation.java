import java.lang.Math;
import java.util.ArrayList;

public class Operation {
public int first;
public int second;

    public ArrayList<Integer> ArrayAddition;


    public Operation(int first, int second) {
        this.first = first;
        this.second = second;
    }

    public int multiplication(int first,int second){
        return first*second;
    }
    public int addition(int first,int second){
        return first+second;
    }
    public int soustraction(int first,int second) {
        return first - second;
    }
    public int exposant(int first,int second){
        return Math.powExact(first,second);
    }
   public boolean isPremier(int any){
       if(any < 2) {
           return false;
       }
       if(any == 2) {
           return true;
       }
       if(any % 2 == 0) {
           return false;
       }
       for(int i = 3; i * i <= any; i += 2) {
           if(any % i == 0) {
               return false;
           }
       }
       return true;
   }

   public int CalculateArrayAddition(int size){
        int sum =0;
       this.ArrayAddition=new ArrayList<>();
       for(int i=0;i<size;i++){
           int randomNum = (int)(Math.random() * 100);
           this.ArrayAddition.add(randomNum);
       }
       for ( int arrayAddition: this.ArrayAddition) {
           sum +=arrayAddition;
       }
       return sum;
   }
    
}
