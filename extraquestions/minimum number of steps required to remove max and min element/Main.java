// minimum number of steps required to remove max and min elamnet
/*import java.util.Scanner;

class Main{
    
    public static void main(String[] args){
        
        Scanner s = new Scanner(System.in);
        
        int n = s.nextInt();
        
        
        int[] ar = new int[n];
        
        for(int i=0;i<n;i++){
            ar[i] = s.nextInt();
        }
        
        
        
        int lc = 0;
        int gc = 0;
        
        
        int l=Integer.MAX_VALUE;
        int h =Integer.MIN_VALUE;
        
        for(int i=0;i<n;i++){
            if(ar[i]<l){
                l=ar[i];
            }
            
        }
        
        for(int i=0;i<n;i++){
            if(ar[i]>h){
                h=ar[i];
            }
            
           
        }
        for(int i=0;i<n;i++){
            if(ar[i]==l){
                lc++;
                break;
            }
            else{
                lc++;
                
            }
            
           
        }
        for(int i=0;i<n;i++){
            if(ar[i]==h){
                gc++;
                break;
            }
            else{
                gc++;
            }
            
           
        }
        
        if(gc>lc){
            
            System.out.print(gc-lc+1);
            
        }
        else if(lc>gc){
            
            System.out.print(lc-gc+1);
            
        }
        else{
            System.out.print(lc);
        }
        
        
      
        
        
    }
}*/
import java.util.Scanner;

class Main
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int a[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = s.nextInt();
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int minIndex = 0, maxIndex = 0;

        for(int i = 0; i < n; i++)
        {
            if(a[i] < min)
            {
                min = a[i];
                minIndex = i;
            }
            if(a[i] > max)
            {
                max = a[i];
                maxIndex = i;
            }
        }
        int front = Math.max(minIndex, maxIndex) + 1;
        int back = n - Math.min(minIndex, maxIndex);
        int both =  Math.min(minIndex, maxIndex) + 1+ n - Math.max(minIndex, maxIndex);
        int result = Math.min(front, Math.min(back, both));

        System.out.println(result);
    }
}
