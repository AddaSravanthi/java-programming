/*Write a program to count the occurrence (frequency) of all elements in an array and print the odd frequency of elements in decreasing order and then print the even frequency of elements in increasing order?

Segregate the odd and even frequency seperately and arrange the odd frequency elements in decreasing order and arrange the even frequency elements in increasing order 

Input :                 First line consists of One integer value represents Array Size.

                            Second line consists of Array Elements in unsorted order

Output :              print the odd frequency of elements in decreasing order and then print the even frequency of elements in increasing order


Constraints:
Array size must be greater than zero or else print "Invalid Input"


Example:
Input 1 :         15

                        10 12 10 22 10 18 15 22 10 22 18 18 12 10 22

Output 1 :

10 - 5

18 - 3

15 - 1

12 - 2

22 - 4

Input 1 :         10

                       93 36 72 36 93 72 93 36 93 93

Output 1 :

93 - 5

36 - 3

72 - 2


Explanation:
NA*/
import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=0)
        {
            System.out.println("Invalid Input");
            return;
        }
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i:arr)
        {
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        List<Map.Entry<Integer,Integer>>li=new ArrayList<>(hm.entrySet());
        List<Map.Entry<Integer,Integer>>odd=new ArrayList<>();
        List<Map.Entry<Integer,Integer>>even=new ArrayList<>();
        for(Map.Entry<Integer,Integer>m:li)
        {
            if(m.getValue()%2==0)
            {
                even.add(m);
            }
            else
            {
                odd.add(m);
            }
        }
        Collections.sort(odd,(a,b)->
        {
            return b.getValue()-a.getValue();
        });
        Collections.sort(even,(a,b)->
        {
            return a.getValue()-b.getValue();
        });
        for(Map.Entry<Integer,Integer>o:odd)
        {
            System.out.println(o.getKey()+" - "+o.getValue());
        }
        for(Map.Entry<Integer,Integer>e:even)
        {
            System.out.println(e.getKey()+" - "+e.getValue());
        }
        
        
    }
}