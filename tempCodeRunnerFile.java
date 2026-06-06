public class june06fn {
    public static void main(String[]args){
        
    }
    public static int countEvenDigits(int num){
        int count=0;
        while(num>0){
            int lastDigit = num % 10;
            if(lastDigit % 2== 0);
            count++;
            num = num/10;
        }
        return count;
    }
    
}