/*Description:
You are given an integer array bubbles where each element represents a water bubble floating in a line.

The absolute value of each element represents the size of the bubble.

The sign represents its direction of movement:

Positive → moving to the right

Negative → moving to the left

All bubbles move at the same speed.

When two bubbles moving in opposite directions collide:

The smaller bubble explodes.

If both bubbles are of the same size, both explode.

Bubbles moving in the same direction will never collide.

Return the final state of the bubbles after all collisions.


Constraints:
Input             : First line of input consists of one integer value represents array size.

                         Second line of input cosists of array elements 

Output          :  Return the final state of the bubbles after all collisions

Constraints  : It is guaranteed that array will not contain zeros.


Example:
Input 1 :     3
                   5 10 -5

Output 1 :  [5, 10]

Input 2 :    2
                  8 -8

Output 2 : [ ]

Input 3 :    3
                 10 2 -5

Output 3 : [10]

Input4 : 6
              3 5 -6 2 -1 4

Output4 : -6 2 4


Explanation:
Input 1 :   3
                 5 10 -5

Output 1 :  [5, 10]

Explanation : 

The bubble 10 (→) collides with –5 (←).
10 is larger, so –5 bursts.
5 and 10 never collide.

 

Input 2 : 2
               8 -8

Output 2 : [ ]

Explanation :

The bubble 8 (→) collides with –8 (←).
Both are equal in size, so both burst.

 

Input 3 : 3
              10 2 -5

Output 3 : [10]

Explanation : 

The bubble 2 (→) collides with –5 (←).
–5 is larger, so 2 bursts.
The bubble 10 (→) collides with –5 (←).
10 is larger, so –5 bursts.

Input4 : 6
              3 5 -6 2 -1 4​

​​​​​​ Output4 : [-6, 2, 4]

Explanation : 

The bubble 5 (→) collides with –6 (←).
–6 is larger, so 5 bursts.
The bubble 3 (→) collides with –6 (←).
–6 is larger, so 3 bursts.
The bubble 2 (→) collides with –1 (←).
2 is larger, so –1 bursts.
No other collisions occur.


import java.util.*;
class Main
{
    static int[] burstBubbles(int n,int a[])
    {
        Stack<Integer> st = new Stack<>();
        for(int arr: a )
        {
            if(arr > 0 || st.isEmpty() || st.peek() < 0)
            {
                st.push(arr);
            }
            else
            {
                int curr = -arr;
                while(!st.isEmpty()&&st.peek()>0&&st.peek()<curr)
                {
                    st.pop();
                }
                if(!st.isEmpty()&&st.peek()>0&&st.peek() == curr)
                {
                    st.pop();
                    continue;
                }
                if(st.isEmpty() || st.peek()<0)
                {
                    st.push(arr);
                }
            }
        }
        int arr[] = new int[st.size()];
        for(int i=st.size()-1;i>=0;i--)
        {
            arr[i]=st.pop();
        }
        return arr;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        
        int n  = sc.nextInt();
        
        int a[] = new int[n];
        
        for(int i = 0;i<n;i++)
            a[i] =  sc.nextInt();
            
        System.out.print(Arrays.toString(burstBubbles(n,a)));
    }
}*/import java.util.*;

class Main {
    public static void main(String args[]) {
       /* int a[] = {4, 2, 3, -1, -5, 2, 7, -1};*/
       //int a[]={13,7,10,-12,-8,-2};
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        int res[] = new int[a.length];
        int size = 0;

        for (int i = 0; i < a.length; i++) 
        {
            int curr = a[i];
            if (curr > 0) 
            {
                res[size++] = curr;
            } 
            else 
            {
                boolean add = true;
                for (int j = size - 1; j >= 0; j--)
                {
                    if (res[j] > 0) 
                    {

                        if (res[j] < -curr) 
                        {
                            size--; 
                        } 
                        else if (res[j] == -curr) 
                        {
                            size--;
                            add = false;
                            break;
                        } 
                        else 
                        {
                            add = false;
                            break;
                        }

                    } 
                    else 
                    {
                        break; 
                    }
                }

                if (add) 
                {
                    res[size++] = curr;
                }
            }
        }
        System.out.print("[");
        int k=0;
        for (int i = 0; i < size; i++) {
            k++;
            if(k==1)
            System.out.print(res[i]);
            else
            System.out.print(", "+res[i]);
        }
        System.out.print("]");
        //System.out.println(Arrays.toString(res));
    }
}