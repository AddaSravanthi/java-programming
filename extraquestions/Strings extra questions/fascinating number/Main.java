//Fascinating number
/*import java.util.*;
class Main
{
    public static void main(String args[])
    {
    
        //Write your code here.
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<0){
            n=-n;
        }
        String k="1",t="2",th="3",f="4",five="5",six="6",se="7",e="8",n1="9";
        if(n<100){
            System.out.print("Invalid Input");
        }else{
            int mul1=n*2;
            int mul2=n*3;
            String res=n+""+mul1+""+mul2;
            if(res.contains(k)&& res.contains(t) && res.contains(th)&&res.contains(f)&& res.contains(five)&& res.contains(six)&& res.contains(se)&&res.contains(e)&&res.contains(n1)){
                System.out.print("Fascinating Number");
            }else{
                System.out.print("Not a Fascinating Number");
            }
        }
            
    }
}*/
import java.util.*;
class Main
{
    public static void main(String args[])
    {
    
        Scanner sc = new Scanner(System.in);
        int n =Math.abs(sc.nextInt());
        if(n==0){
            System.out.print("Invalid Input");
            return;
        }
        if(n<100){
            System.out.print("Invalid Input");
            return;
        }
        String s1= "";
        s1 = s1+(n*1);
        String s2 = "";
        s2 = s2+(n*2);
        String s3 = "";
        s3 = s3+(n*3);
        String result = s1+s2+s3;
        boolean b = true;

        char arr[]= result.toCharArray();

        // ✅ FIXED LOGIC STARTS HERE
        /*int freq[] = new int[10];

        for(int i =0; i<arr.length; i++){
            int d = arr[i] - '0';

            if(d != 0){
                freq[d]++;
            }
        }

        b = true;

        for(int i=1;i<=9;i++){
            if(freq[i] != 1){
                b = false;
                break;
            }
        }*/
        // ✅ FIX ENDS HERE
        int freq[]=new int[10];
        for(int i=0;i<arr.length;i++)
        {
            int d=arr[i]-'0';
            if(d!=0)
            {
                freq[d]++;
            }
        }
        for(int i=1;i<=9;i++)
        {
            if(freq[i]!=1)
            {
                b=false;
                break;
            }
        }
        

        if(b){
            System.out.print("Fascinating Number");
        }
        else{
            System.out.print("Not a Fascinating Number");
        }
    }
}