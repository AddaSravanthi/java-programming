import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        ArrayList<Integer> al=new ArrayList();
        int n=s.nextInt();
        for(int i=0;i<n;i++)
        {
            al.add(s.nextInt());
        }
        /*for(int i=0;i<al.size();i++)
        {
            if(al.get(i)%4==0)
            {
                System.out.print(al.remove(i)+" ");
                i--;
            }
        }
    System.out.println(al+" ");
       for( Integer x :al)
        {
            System.out.print(x+" ");
        }*/
        al.removeIf((x) -> x%4==0);
        System.out.print(al+" ");
        
    }
}