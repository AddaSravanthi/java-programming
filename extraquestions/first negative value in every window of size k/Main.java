//first negative value in every window of size k
import java.util.Scanner;
class Main {
    public static void main(String []asdf)
    {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int c=0;
      int a[]=new int[n];
      for(int i=0;i<n;i++)
      {
          a[i]=sc.nextInt();
      }
      int k=sc.nextInt();
      if(k>0 && k<=n)
      {
     /* for(int i=0;i<=n-k;i++)
      {
          for(int j=i;j<i+k;j++)
          {
              if(a[j]<0)
              {
                  c++;
                  System.out.print(a[j]+" ");
                  break;
              }
          }
      }*/
      for(int i=0;i<=n-k;i++)
      {
          int p=0;
          for(int j=i;j<i+k;j++)
          {
              if(a[j]<0)
              {
                  c++;
                  p=a[j];
                  break;
              }
          }
          System.out.println(p);
      }
      if(c==0)
      {
          System.out.println("No Numbers");
      }
      }
      else
      {
          System.out.println("Invalid Key Value");
      }
      
    }
}
