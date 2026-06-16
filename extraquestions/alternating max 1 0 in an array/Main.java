import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=0)
        {
            System.out.print("Invalid Input");
            return;
        }
        
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        
        int maxlen=1;
        int cur=1;
        
        for(int i=1;i<n;i++)
        {
            if(a[i] !=a[i-1])
            {
                cur++;
                maxlen=Math.max(maxlen,cur);
            }
            else
            {
                cur=1;
            }
        }
        System.out.println(maxlen);
    }
}
/*import java.util.*;
class Aakash{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<1){
            System.out.println("Invalid Input");
            return;
        }
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int tt=0,cur=0;
        for(int i=1;i<n;i++){
            if((arr[i]==0 && arr[i-1]==1)|| (arr[i]==1 && arr[i-1]==0)){
                cur++;
            }else{
                cur=0;
            }
            tt=Math.max(tt,cur);
        }
        System.out.println(tt+1);
    }
}
*/