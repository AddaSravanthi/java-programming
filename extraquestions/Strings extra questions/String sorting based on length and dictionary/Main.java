import java.util.*;
class Main
{
    public static void main(String args[])
    {
        //Write your code here.    
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String n[] = a.split(" ");
        for(int i=0;i<n.length;i++){
            for(int j=i+1;j<n.length;j++){
                int k = n[i].length();
                int l = n[j].length();
                if((k>l) || ((k==l) && n[i].compareToIgnoreCase(n[j])>0)){
                    String t = n[i];
                    n[i] = n[j];
                    n[j] = t;
                }
            }
        }
        for(int i=0;i<n.length;i++)
            System.out.println(n[i]);
    }
}