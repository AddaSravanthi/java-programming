import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String m=s.nextLine();
        String a[]=m.split(" ");
        ArrayList<String> e=new ArrayList<>();
        ArrayList<String> o=new ArrayList<>();
        int c=0,d=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i].length()%2==0)
            {
                e.add(a[i]);
                c++;
            }
            else{
                o.add(a[i]);
                d++;
            }
            for(int j=0;j<a.length;j++)
            {
                if(a[i].length() < a[j].length())
                {
                    String t=a[i];
                    a[i]=a[j];
                    a[j]=t;
                }
            }
        }
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println();
        System.out.print(e);
        System.out.println();
        System.out.print(o);
        System.out.println();
        System.out.print(c+d);
    }
}